package com.demshin.medpro.dao;

import javax.persistence.NoResultException;
import javax.persistence.NonUniqueResultException;
import javax.persistence.TypedQuery;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.demshin.medpro.entities.UserProfile;

@Repository
public class UserProfileDaoImpl extends GenericDaoImpl<UserProfile> implements UserProfileDao {
	private static final Logger logger = LoggerFactory.getLogger(UserProfileDaoImpl.class);

	@Override
	public UserProfile getByType(String type) {
		logger.debug("Trying to find User type by type: {}", type);
		UserProfile userProfile = null;
		TypedQuery<UserProfile> query = em.createQuery("select e from UserProfile e where e.type=:type",
				UserProfile.class);
		query.setParameter("type", type);
		try {
			userProfile = query.getSingleResult();
		} catch (NoResultException e) {
			logger.debug("User Profile {} doesn't exist", type);
		} catch (NonUniqueResultException e) {
			logger.debug("More than one User Profile with type {} exist", type);
		}
		logger.debug("Returning userProfile by type: {}", type);
		return userProfile;
	}

}
