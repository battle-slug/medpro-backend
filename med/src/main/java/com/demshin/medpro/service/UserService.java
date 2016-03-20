package com.demshin.medpro.service;

import com.demshin.medpro.entities.ClinicUserRegistrationDTO;
import com.demshin.medpro.entities.User;
import com.demshin.medpro.exception.IllegalDataException;

public interface UserService {
	User findById(int id);

	User findByUsername(String username);
	
	User create(User user);
	
	void create(ClinicUserRegistrationDTO clinReg) throws IllegalDataException;
}
