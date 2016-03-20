package com.demshin.medpro.dao;

import javax.persistence.TypedQuery;

import org.springframework.stereotype.Repository;

import com.demshin.medpro.entities.UserProfile;
@Repository
public class UserProfileDaoImpl extends GenericDaoImpl<UserProfile>implements UserProfileDao {

	@Override
	public UserProfile getByType(String type) {
		TypedQuery<UserProfile> query = em.createQuery("select e from UserProfile e where e.type=:type", UserProfile.class);
		query.setParameter("type", type);
		return query.getSingleResult();
	}

}
