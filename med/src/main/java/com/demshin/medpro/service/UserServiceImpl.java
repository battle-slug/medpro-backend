package com.demshin.medpro.service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.transaction.Transactional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.demshin.medpro.dao.UserDao;
import com.demshin.medpro.dto.ClinicUserDTO;
import com.demshin.medpro.entities.Clinic;
import com.demshin.medpro.entities.State;
import com.demshin.medpro.entities.User;
import com.demshin.medpro.entities.UserProfile;
import com.demshin.medpro.exception.IllegalDataException;
import com.demshin.medpro.util.StateType;
import com.demshin.medpro.util.UserProfileType;
import com.demshin.medpro.validators.ClinicValidationService;
import com.demshin.medpro.validators.UserValidationService;

@Service
@Transactional
public class UserServiceImpl implements UserService {
	private static final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

	private static final String USERNAME_EXISTS_MESSAGE = "Login is already in use";

	@Autowired
	private UserValidationService userValidationService;

	@Autowired
	private ClinicValidationService clinicValidationService;

	@Autowired
	private UserDao dao;

	@Autowired
	private UserProfileService userProfileService;

	@Autowired
	private StateService stateService;

	// @Autowired
	// private UserProfileDao profileDao;

	@Autowired
	private ClinicService clinicService;

	@Override
	public User findById(int id) {
		logger.debug("Trying to find user by id {}", id);
		User user = null;
		try {
			user = (User) dao.find(id);
		} catch (ClassCastException e) {
			logger.debug("No user with id {} found", id);
		}
		logger.warn("Returning user {} found by id {}", user, id);
		return user;
	}

	@Override
	public User loadUserByUsername(String username)  throws UsernameNotFoundException{
		logger.debug("Trying to find user by username: {}", username);
		User user = dao.findByUsername(username);
		logger.debug("Returning user {} found by username {}", user, username);
		if (user == null) {
			throw new UsernameNotFoundException("Username not found: " + username);
		}
		return user;
	}

	@Override
	public User create(User user) {
		dao.create(user);
		return user;
	}

	private String hashPass(String pass) {
		logger.debug("Hashing password");
		BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
		String encrypted = passwordEncoder.encode(pass);
		logger.debug("Returning encrypted password {}", encrypted);
		return encrypted;
	}

	@Override
	public void create(ClinicUserDTO clinReg) throws IllegalDataException {
		logger.debug("Creating new user");
		Clinic clinic = clinReg.getClinic();
		User user = clinReg.getUser();
		List<String> errors = userValidationService.validateEmail(user.getEmail());
		errors.addAll(userValidationService.validateLogin(user.getUsername()));
		errors.addAll(userValidationService.validatePassword(user.getPassword()));

		errors.addAll(clinicValidationService.validateCommercialName(clinic.getCommercial_name()));
		errors.addAll(clinicValidationService.validateEmail(clinic.getEmail()));
		errors.addAll(clinicValidationService.validatePhone(clinic.getPhone()));

		if (dao.findByUsername(user.getUsername()) != null) {
			errors.add(UserServiceImpl.USERNAME_EXISTS_MESSAGE);
		}
		if (!errors.isEmpty()) {
			logger.debug("Found errors during validation: {}", errors.toArray());
			IllegalDataException e = new IllegalDataException();
			e.setCauses(errors);
			throw e;
		}
		State stateClinic = stateService.getByType(StateType.CREATED.getName());
		if (stateClinic == null) {
			stateClinic = new State();
		}
		State stateUser = stateService.getByType(StateType.ACTIVE.getName());
		if (stateUser == null) {
			stateUser = new State(StateType.ACTIVE.getName());
		}
		clinic.setState(stateClinic);
		user.setState(stateUser);
		user.setClinic(clinic);
		user.setPassword(hashPass(user.getPassword()));
		Set<UserProfile> profiles = new HashSet<UserProfile>();
		UserProfile profile = userProfileService.getByType(UserProfileType.CLINIC.getUserProfileType());
		if (profile == null) {
			profile = new UserProfile();
		}
		profiles.add(profile);
		user.setUserProfiles(profiles);
		dao.create(user);
	}

	@Override
	public User findByClinicId(Long clinic_id) {
		User user = dao.getByClinicId(clinic_id);
		return user;
	}

}
