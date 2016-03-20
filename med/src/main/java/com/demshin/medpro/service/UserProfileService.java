package com.demshin.medpro.service;

import com.demshin.medpro.entities.UserProfile;

public interface UserProfileService {
	UserProfile getByType(String type);
}
