package com.demshin.medpro.service;

import java.util.List;
import java.util.Map;

import com.demshin.medpro.dto.ReviewDTO;
import com.demshin.medpro.entities.Review;
import com.demshin.medpro.exception.IllegalDataException;

public interface ReviewService {
	void save(ReviewDTO reviewDto) throws IllegalDataException;

	List<Review> getByDoctorId(Long id);

	List<Review> getByDoctorProfileId(Long id);

	List<Review> getByClinicIdI(Long id);

	Review save(Review review);

	Map<String, Object> getByFilter(Long clinicId, long doctorProfileId, long specialityId,
	        String orderBy, int page, String beginning, String end);

	void report(long appointmentReview)
	        throws IllegalDataException;
}
