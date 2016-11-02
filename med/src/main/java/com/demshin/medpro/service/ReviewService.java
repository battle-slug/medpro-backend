package com.demshin.medpro.service;

import java.util.List;

import com.demshin.medpro.dto.ReviewDTO;
import com.demshin.medpro.entities.Review;

public interface ReviewService {
	void save(ReviewDTO reviewDto);

	List<Review> getByDoctorId(Long id);

	List<Review> getByDoctorProfileId(Long id);

	List<Review> getByClinicIdI(Long id);

	Review save(Review review);
}
