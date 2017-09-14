package com.demshin.medpro.service;

import java.util.Locale;

import javax.mail.MessagingException;

import org.springframework.security.core.userdetails.UserDetailsService;

import com.demshin.medpro.dto.ClinicUserDTO;
import com.demshin.medpro.entities.User;
import com.demshin.medpro.exception.IllegalDataException;

public interface UserService extends UserDetailsService {
	User findById(Long id);

	User create(User user);

	User update(User user);

	void create(ClinicUserDTO clinReg) throws IllegalDataException;

	User findByClinicId(Long clinic_id);

	void updateLastLoginTimeByName(String username);

	void incrementLoginFailingAttempts(String username);

	void zeroLoginAttempts(String username);

	User findByEmail(String email);

	void generateAndSendPassword(Long clinicId, String email, Locale local)
	        throws IllegalDataException, MessagingException;

	void sendInvitationEmail(Long clinicId, String email, Locale local)
			throws IllegalDataException, MessagingException;

	void generateAndSendPasswordForAnonimous(String email, Locale locale)
	        throws IllegalDataException, MessagingException;;
}
