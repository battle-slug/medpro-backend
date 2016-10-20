package com.demshin.medpro.dao;

import com.demshin.medpro.entities.User;

public interface UserDao extends GenericDao{
    User findByUsername(String username);

	User getByClinicId(Long clinic_id);

	User findByEmail(String email);
}
