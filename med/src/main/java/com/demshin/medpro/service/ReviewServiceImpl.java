package com.demshin.medpro.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demshin.medpro.dao.ReviewDao;
import com.demshin.medpro.dto.ClinicDoctorReviewPair;
import com.demshin.medpro.dto.ReviewDTO;
import com.demshin.medpro.entities.Appointment;
import com.demshin.medpro.entities.Patient;
import com.demshin.medpro.entities.Review;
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
	public void save(ReviewDTO reviewDto) {
		if (reviewDto == null) {
			return;
		}
		Appointment appointment = appointmentService.get(reviewDto.getAppointmentId());
		if (appointment == null) {
			return;
		}

		Patient patient = appointment.getPatient();
		String[] nameSplit = patient.getName().split(" ");

		Review reviewClinic = new Review();
		reviewClinic.setAuthorName(nameSplit[0]);
		reviewClinic.setReviewText(reviewDto.getClinicReviewText());
		reviewClinic.setScore(reviewDto.getClinicScore());
		save(reviewClinic);

		Review reviewDoctor = new Review();
		reviewDoctor.setAuthorName(nameSplit[0]);
		reviewDoctor.setReviewText(reviewDto.getDoctorReviewText());
		reviewDoctor.setScore(reviewDto.getDoctorScore());
		save(reviewDoctor);

		appointment.setClinicReview(reviewClinic);
		appointment.setDoctorReview(reviewDoctor);
		appointment.setToken(null);
		try {
			appointmentService.create(appointment);
		} catch (IllegalDataException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public Map<String, Object> getByFilter(Long clinicId, long doctorProfileId, long specialityId,
	        String orderBy, int pageNumber, String beginning, String end) {
		Map<String, Object> results = new HashMap<>();
		List<ClinicDoctorReviewPair> reviews = dao.getByFilter(doctorProfileId, beginning, end,
		        orderBy, pageNumber, Constants.PAGE_SIZE);

		long counter = dao.countForFilter(doctorProfileId, beginning, end);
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
