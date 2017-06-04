package com.demshin.medpro.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;

import com.demshin.medpro.dto.DoctorProfileDTO;
import com.demshin.medpro.entities.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demshin.medpro.dao.ReviewDao;
import com.demshin.medpro.dto.ClinicDoctorReviewPair;
import com.demshin.medpro.dto.ReviewDTO;
import com.demshin.medpro.exception.IllegalDataException;
import com.demshin.medpro.util.Constants;

@Service
@Transactional
public class ReviewServiceImpl implements ReviewService {

    private static final Logger logger = LoggerFactory.getLogger(ReviewServiceImpl.class);

    @Autowired
    ReviewDao dao;

    @Autowired
    AppointmentService appointmentService;

    @Autowired
    DoctorProfileService doctorProfileService;

    @Autowired
    ClinicService clinicService;

    @Autowired
    CountersService countersService;

    @Override
    public Review save(Review review) {

        return dao.save(review);
    }

    @Override
    public List<Review> getByDoctorId(Long id) {
        return dao.getByDoctorId(id);
    }

    @Override
    public List<Review> getByDoctorProfileId(Long id) {
        return dao.getByDoctorProfileId(id);
    }

    @Override
    public List<Review> getByClinicIdI(Long id) {
        return dao.getByClinicId(id);
    }

    @Override
    public void save(ReviewDTO reviewDto) throws IllegalDataException {
        if (reviewDto == null) {
            logger.info("Review is null, nothing to save");
            return;
        }
        Appointment appointment = appointmentService.get(reviewDto.getAppointmentId());
        if (appointment == null) {
            logger.info("Appointment with id {} doesn't exist.", reviewDto.getAppointmentId());
            return;
        }
        if (appointment.getToken() == null || !appointment.getToken().equals(reviewDto.getT())) {
            logger.info("Token {} doesn't coincide with the appointment's token", reviewDto.getT());
            return;
        }

        Patient patient = appointment.getPatient();

        Review reviewClinic = new Review();
        reviewClinic.setReviewText(reviewDto.getClinicReviewText());
        reviewClinic.setScore(reviewDto.getClinicScore());
        reviewClinic.setPatient(patient);


        Review reviewDoctor = new Review();
        reviewDoctor.setReviewText(reviewDto.getDoctorReviewText());
        reviewDoctor.setScore(reviewDto.getDoctorScore());
        reviewDoctor.setPatient(patient);

        if (patient.getName() != null) {
            String[] nameSplit = patient.getName().split(" ");
            String authorName = nameSplit.length > 1 ? nameSplit[0] : "Anonimous";
            reviewClinic.setAuthorName(authorName);
            reviewDoctor.setAuthorName(authorName);
        }

        save(reviewClinic);
        save(reviewDoctor);

        Long doctorProfileId = appointment.getDoctorProfileId();

        appointment.setClinicReview(reviewClinic);
        appointment.setDoctorReview(reviewDoctor);
        appointment.setToken(null);
        DoctorProfileDTO doctorProfile = doctorProfileService.getDoctorProfileDetails(Long.toString(doctorProfileId));
        doctorProfile.setRating(getDoctorAverageRating(doctorProfile, reviewDoctor));
        doctorProfile.setReviewsNumber(doctorProfile.getReviewsNumber() ==
                null ? 1 : doctorProfile.getReviewsNumber() + 1);
        doctorProfileService.saveWithSchedule(doctorProfile);
        reviewDoctor.setDoctorProfileId(doctorProfileId);

        Clinic clinic = clinicService.get(doctorProfile.getClinic_id());
        reviewClinic.setClinicId(doctorProfile.getClinic_id());

        clinicService.changeRatingAndReviewNumber(doctorProfile.getClinic_id(), getClinicAverageRating(clinic,
                reviewClinic), clinic.getReviewsNumber() == null ? 1 : clinic.getReviewsNumber() + 1);

        Counters counters = countersService.get();
        // Twice because we actually save two reviews: one for doctor and one for clinic.
        counters.incrementReviewsNumber();
        counters.incrementReviewsNumber();
        countersService.save(counters);

        try {
            appointmentService.create(appointment);
        } catch (IllegalDataException e) {
            logger.warn("Error saving new review for appointment {}", appointment.getId());
            e.printStackTrace();
        }
    }

    private int getDoctorAverageRating(DoctorProfile doctorProfile, Review review) {
        int initialAverageRating = doctorProfile.getRating() == null ? 0 : doctorProfile.getRating();
        int initialReviewNumber = doctorProfile.getReviewsNumber() == null ? 0 : doctorProfile.getReviewsNumber();
        int reviewScore = review.getScore();

        return Math.round((initialAverageRating * initialReviewNumber + reviewScore)
                / (++initialReviewNumber));
    }

    private int getClinicAverageRating(Clinic clinic, Review review) {
        int initialAverageRating = clinic.getRating() == null ? 0 : clinic.getRating();
        int initialReviewNumber = clinic.getReviewsNumber() == null ? 0 : clinic.getReviewsNumber();
        int reviewScore = review.getScore();

        return Math.round((initialAverageRating * initialReviewNumber + reviewScore)
                / (++initialReviewNumber));
    }

    @Override
    public Map<String, Object> getByFilter(Long clinicId, long doctorProfileId, long specialityId,
                                           String orderBy, int pageNumber, String beginning, String end) {
        Map<String, Object> results = new HashMap<>();
        List<ClinicDoctorReviewPair> reviews = dao.getByFilter(clinicId, doctorProfileId, beginning, end,
                orderBy, pageNumber, Constants.PAGE_SIZE);

        long counter = dao.countForFilter(clinicId, doctorProfileId, beginning, end);
        // We need to divide counter by 2 because it counts sum of clinic
        // reviews and doctor reviews while we return combined.
        int maxPage = (int) Math.ceil((Math.ceil(counter / 2) / (double) Constants.PAGE_SIZE));
        results.put("maxPage", maxPage);
        results.put("resultSet", reviews);
        results.put("currentPage", pageNumber);
        return results;
    }

    @Override
    public void report(long appointmentId)
            throws IllegalDataException {
        List<Review> reviews = dao.getByAppointmentId(appointmentId);
        for (Review review : reviews) {
            review.setReported(true);
            dao.save(review);
        }
    }

}
