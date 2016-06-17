package com.demshin.medpro.dao;

import java.util.List;

import com.demshin.medpro.entities.Review;

public interface ReviewDao {
	Review save(Review review);

	List<Review> getByDoctorId(Long id);

	List<Review> getByDoctorProfileId(Long id);

	List<Review> getByClinicIdI(Long id);
}
