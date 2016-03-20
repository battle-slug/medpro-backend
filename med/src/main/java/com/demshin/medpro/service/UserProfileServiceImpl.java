package com.demshin.medpro.service;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demshin.medpro.dao.UserProfileDao;
import com.demshin.medpro.entities.UserProfile;

@Service
@Transactional
public class UserProfileServiceImpl implements UserProfileService {

	@Autowired
	UserProfileDao dao;

	@Override
	public UserProfile getByType(String type) {
		return dao.getByType(type);
	}

}
