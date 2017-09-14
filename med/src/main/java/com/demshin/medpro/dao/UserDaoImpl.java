package com.demshin.medpro.dao;

import javax.persistence.NoResultException;
import javax.persistence.NonUniqueResultException;
import javax.persistence.TypedQuery;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.demshin.medpro.entities.User;

@Repository
public class UserDaoImpl extends GenericDaoImpl<User>implements UserDao {
	private static final Logger logger = LoggerFactory.getLogger(UserDaoImpl.class);

	@Override
	public User findByUsername(String username) {
		logger.debug("Trying to find user by username: {}", username);
		User user = null;
		TypedQuery<User> query = em.createQuery(
		        "select u from User u left join fetch u.clinic left join fetch u.state where u.username=:username",
		        User.class);
		query.setParameter("username", username);
		try {
			user = query.getSingleResult();
		} catch (NoResultException e) {
			logger.debug("User {} doesn't exist", username);
		} catch (NonUniqueResultException e) {
			logger.debug("More than one user with username {} exist", username);
		}
		logger.debug("Returning user by username: {}", username);
		return user;
	}
	
	@Override
	public Object create(Object t) {
		t = this.em.merge(t);
		return t;
	}

	@Override
	public User getByClinicId(Long clinic_id) {
		logger.info("Trying to find user by clinic_id: {}", clinic_id);
		User user = null;
		TypedQuery<User> query = em.createQuery("select u from User u join fetch u.clinic where u.clinic_id=:clinic_id", User.class);
		query.setParameter("clinic_id", clinic_id);
		try {
			user = query.getSingleResult();
		} catch (NoResultException e) {
			logger.info("User for clinic_id {} doesn't exist", clinic_id);
		} catch (NonUniqueResultException e) {
			logger.info("More than one user for clinic_id {} exist", clinic_id);
		}
		logger.info("Returning user by clinic_id: {}", clinic_id);
		return user;
	}

	@Override
	public User findByEmail(String email) {
		logger.info("Trying to find user with email: {}", email);
		User user = null;
		TypedQuery<User> query = em.createQuery(
		        "select u from User u join fetch u.clinic where u.email=:email", User.class);
		query.setParameter("email", email);
		try {
			user = query.getSingleResult();
		} catch (NoResultException e) {
			logger.info("User with email: {} doesn't exist", email);
		} catch (NonUniqueResultException e) {
			logger.info("More than one user with email: {} exist", email);
		}
		logger.info("Returning user with email: {}", email);
		return user;
	}

}
