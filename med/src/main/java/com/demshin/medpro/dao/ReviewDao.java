package com.demshin.medpro.dao;

import java.util.List;

import com.demshin.medpro.dto.ClinicDoctorReviewPair;
import com.demshin.medpro.entities.Review;

public interface ReviewDao {
	Review save(Review review);

	List<Review> getByDoctorId(Long id);

	List<Review> getByDoctorProfileId(Long id);

	List<Review> getByClinicId(Long id);

	List<Review> getByAppointmentId(Long id);

	List<ClinicDoctorReviewPair> getByFilter(Long clinicId, Long doctorProfileId, String startDate, String endDate,
											 String orderBy, Integer pageNumber, Integer pageSize);

	long countForFilter(Long clinicId, Long doctorProfileId, String beginning, String end);
}
