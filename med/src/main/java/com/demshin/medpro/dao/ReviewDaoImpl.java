package com.demshin.medpro.dao;

import java.util.LinkedList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;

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
		return null;
	}

	@Override
	public List<Review> getByDoctorId(Long id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Review> getByDoctorProfileId(Long id) {
		logger.info("Getting List of reviews for doctorProfile_id {}", id);
		List<Review> reviews = new LinkedList<Review>();
		TypedQuery<Review> query = em.createQuery(
				"select distinct r from Review r where r.doctorProfileId = :doctorProfile_id", Review.class);
		query.setParameter("doctorProfile_id", id);
		try {
			reviews = query.getResultList();
		} catch (NoResultException e) {
			logger.warn("Doctor profile with id {} doesn't have reviews", id);
		}
		return reviews;
	}

	@Override
	public List<Review> getByClinicIdI(Long id) {
		logger.info("Getting List of reviews for clinic_id {}", id);
		List<Review> reviews = new LinkedList<Review>();
		TypedQuery<Review> query = em.createQuery(
				"select distinct r from Review r where r.clinicId = :clinicId", Review.class);
		query.setParameter("clinicId", id);
		try {
			reviews = query.getResultList();
		} catch (NoResultException e) {
			logger.warn("Clinic with id {} doesn't have reviews", id);
		}
		return reviews;
	}

}
