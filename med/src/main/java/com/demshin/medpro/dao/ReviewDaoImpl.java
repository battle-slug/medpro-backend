package com.demshin.medpro.dao;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.demshin.medpro.entities.Review;
@Repository
public class ReviewDaoImpl implements ReviewDao {
	private static final Logger logger = LoggerFactory.getLogger(ReviewDaoImpl.class);
	@PersistenceContext
	protected EntityManager em;

	@Override
	public Review save(Review review) {
		em.persist(review);
		em.flush();
		return review;
	}

	@Override
	public List<Review> getByDoctorId(Long id) {
		logger.info("Fetching reviews for doctor id {}", id);

		List<Review> reviews = new ArrayList<>();

		Query query = em.createNativeQuery(
		        "select review.* from review join appointment on review_id = doctorreviewid join doctorprofile on appointment.doctorprofile_id=doctorprofile.doctorprofile_id where doctorprofile.`doctorBase_doctor_id`=:doctor_id",
		        Review.class);
		query.setParameter("doctor_id", id);

		try {
			reviews = query.getResultList();
			logger.info("Found {} reviews for doctor id {}", reviews.size(), id);
		} catch (NoResultException e) {
			logger.warn("No reviews for doctor id {} found", id);
		}
		return reviews;
	}

	@Override
	public List<Review> getByDoctorProfileId(Long id) {
		logger.info("Getting List of reviews for doctorProfile_id {}", id);
		List<Review> reviews = new LinkedList<Review>();
		Query query = em.createNativeQuery(
		        "select review.* from review join appointment on review_id = doctorreviewid where appointment.doctorprofile_id=:doctorProfile_id",
		        Review.class);
		query.setParameter("doctorProfile_id", id);
		try {
			reviews = query.getResultList();
		} catch (NoResultException e) {
			logger.warn("Doctor with id {} doesn't have reviews", id);
		}
		return reviews;
	}

	@Override
	public List<Review> getByClinicIdI(Long id) {

		logger.info("Fetching reviews for clinic id {}", id);

		List<Review> reviews = new ArrayList<>();

		Query query = em.createNativeQuery(
		        "select review.* from review join appointment on review_id = clinicreviewid join doctorprofile on appointment.doctorprofile_id=doctorprofile.doctorprofile_id where doctorprofile.clinic_id=:clinic_id",
		        Review.class);
		query.setParameter("clinic_id", id);
		try {
			reviews = query.getResultList();
			logger.info("Returning {} reviews for clinic with id {}", reviews.size(), id);
		} catch (NoResultException e) {
			logger.info("Clinic with id {} doesn't have reviews", id);
		}
		return reviews;
	}

}
