package com.demshin.medpro.service;

import org.springframework.security.core.userdetails.UserDetailsService;

import com.demshin.medpro.entities.ClinicUserRegistrationDTO;
import com.demshin.medpro.entities.User;
import com.demshin.medpro.exception.IllegalDataException;

public interface UserService extends UserDetailsService {
	User findById(int id);
	
	User create(User user);
	
	void create(ClinicUserRegistrationDTO clinReg) throws IllegalDataException;
}
