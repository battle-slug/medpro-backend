package com.demshin.medpro.service;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demshin.medpro.dao.ReviewDao;
import com.demshin.medpro.dto.ReviewDTO;
import com.demshin.medpro.entities.Appointment;
import com.demshin.medpro.entities.Patient;
import com.demshin.medpro.entities.Review;
import com.demshin.medpro.exception.IllegalDataException;

@Service
@Transactional
public class ReviewServiceImpl implements ReviewService {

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
		return dao.getByClinicIdI(id);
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

}
