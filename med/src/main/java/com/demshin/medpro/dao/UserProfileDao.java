package com.demshin.medpro.dao;

import com.demshin.medpro.entities.UserProfile;

public interface UserProfileDao extends GenericDao {
	UserProfile getByType(String type);
}
