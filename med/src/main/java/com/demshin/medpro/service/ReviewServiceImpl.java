package com.demshin.medpro.service;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demshin.medpro.dao.ReviewDao;
import com.demshin.medpro.entities.Review;

@Service
@Transactional
public class ReviewServiceImpl implements ReviewService {

	@Autowired
	ReviewDao dao;

	@Override
	public Review save(Review review) {
		dao.save(review);
		return review;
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

}
