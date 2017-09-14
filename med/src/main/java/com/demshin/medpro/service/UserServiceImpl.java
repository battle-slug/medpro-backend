package com.demshin.medpro.service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import javax.mail.MessagingException;
import javax.transaction.Transactional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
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
import com.demshin.medpro.mail.EmailService;
import com.demshin.medpro.util.Constants;
import com.demshin.medpro.util.StateType;
import com.demshin.medpro.util.UserProfileType;
import com.demshin.medpro.util.Utils;
import com.demshin.medpro.validation.ValidationService;
import com.google.common.base.Strings;

@Service
@Transactional
public class UserServiceImpl implements UserService {
    private static final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

    private static final String USERNAME_EXISTS_MESSAGE = "Login is already in use";

    @Autowired
    private ValidationService validationService;

    @Autowired
    private UserDao dao;

    @Autowired
    private UserProfileService userProfileService;

    @Autowired
    private StateService stateService;

    @Autowired
    private ClinicService clinicService;

    @Autowired
    EmailService emailService;

    // @Autowired
    // PasswordEncoder passwordEncoder;
    // private static final BCryptPasswordEncoder passwordEncoder = new
    // BCryptPasswordEncoder();

    @Override
    public User findById(Long id) {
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
    public User loadUserByUsername(String username) throws UsernameNotFoundException {
        logger.debug("Trying to find user by username: {}", username);
        User user = dao.findByUsername(username);
        logger.debug("Returning user: {} found by username {}", user, username);
        if (user == null) {
            logger.warn("Username: {} not found, refused.", username, user.getState().getType());
            throw new UsernameNotFoundException("Username not found: " + username);
        } else if (!user.getState().getType().equals(StateType.ACTIVE.getState())) {
            logger.warn("Not active user: {} having state {} tries to login, refused.",
                    username, user.getState().getType());
            throw new UsernameNotFoundException("Username not active: " + username);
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
        // logger.debug("Creating new user");
        // Clinic clinic = clinReg.getClinic();
        // UserDTO user = clinReg.getUser();
        // List<String> errors =
        // validationService.validateEmail(user.getEmail());
        // errors.addAll(validationService.validatePassword(user.getPassword()));
        //
        // errors.addAll(validationService.validateNotEmptyField(clinic.getCommercial_name()));
        // errors.addAll(validationService.validateEmail(clinic.getEmail()));
        // errors.addAll(validationService.validatePhone(clinic.getPhone()));
        //
        // if (dao.findByUsername(user.getUsername()) != null) {
        // errors.add(UserServiceImpl.USERNAME_EXISTS_MESSAGE);
        // }
        // if (!errors.isEmpty()) {
        // logger.debug("Found errors during validation: {}", errors.toArray());
        // IllegalDataException e = new IllegalDataException();
        // e.setCauses(errors);
        // throw e;
        // }
        // State stateClinic =
        // stateService.getByType(StateType.CREATED.getName());
        // if (stateClinic == null) {
        // stateClinic = new State();
        // }
        // State stateUser = stateService.getByType(StateType.ACTIVE.getName());
        // if (stateUser == null) {
        // stateUser = new State(StateType.ACTIVE.getName());
        // }
        // clinic.setState(stateClinic);
        // user.setState(stateUser);
        // user.setClinic(clinic);
        // user.setPassword(hashPass(user.getPassword()));
        // Set<UserProfile> profiles = new HashSet<UserProfile>();
        // UserProfile profile =
        // userProfileService.getByType(UserProfileType.CLINIC.getUserProfileType());
        // if (profile == null) {
        // profile = new UserProfile();
        // }
        // profiles.add(profile);
        // user.setUserProfiles(profiles);
        // dao.create(user);
    }

    @Override
    public User findByClinicId(Long clinic_id) {
        User user = dao.getByClinicId(clinic_id);
        return user;
    }

    @Override
    public User update(User user) {
        return (User) dao.update(user);
    }

    @Override
    public void updateLastLoginTimeByName(String username) {
        User user = loadUserByUsername(username);
        user.setLastLogin(new Date());
        update(user);
    }

    @Override
    public void incrementLoginFailingAttempts(String username) {
        User user = loadUserByUsername(username);
        user.setLoginFailedAttempts(user.getLoginFailedAttempts()+1);
        user.setLastFailingAttempt(new Date());
        update(user);
    }

    @Override
    public void zeroLoginAttempts(String username) {
        User user = loadUserByUsername(username);
        user.setLoginFailedAttempts(0);
        update(user);
    }

    @Override
    public User findByEmail(String email) {
        return dao.findByEmail(email);
    }

    @Override
    public void generateAndSendPassword(Long clinicId, String email, Locale locale)
            throws IllegalDataException, MessagingException {
        if (clinicId == null || email == null || locale == null) {
            IllegalDataException e = new IllegalDataException();
            List<String> errors = new ArrayList<String>();
            errors.add("One or more parameters are null.");
            e.setCauses(errors);
            throw e;
        }
        String password = Utils.randomString(Constants.DEFAULT_PASSWORD_LENGTH);
        String encodedPassword = hashPass(password);
        User user = findByClinicId(clinicId);
        // if there is a user associated with the clinic,
        if (user != null) {
            // we need to check if the email provided is different and we need
            // to store a new one;
            String currentEmail = user.getEmail();
            // and if the email is changed,
            if (!email.equals(currentEmail)) {
                // we need to check if the new email is not associated with some
                // other user and
                // it's safe to use it.
                User otherUser = findByEmail(email);
                // and if we found some user that could be the user that we
                // already have
                if (otherUser != null) {
                    // and if not, that means the email cannot be used
                    // because it's already used.
                    IllegalDataException e = new IllegalDataException();
                    List<String> errors = new ArrayList<String>();
                    errors.add("Email is already in use.");
                    e.setCauses(errors);
                    throw e;

                }
                user.setEmail(email);
            }
        } else {
            user = new User();
            User otherUser = findByEmail(email);
            if (otherUser != null) {
                IllegalDataException e = new IllegalDataException();
                List<String> errors = new ArrayList<String>();
                errors.add("Email is already in use.");
                e.setCauses(errors);
                throw e;

            }
            user.setEmail(email);
            Clinic clinic = clinicService.get(clinicId);
            if (clinic == null) {
                IllegalDataException e = new IllegalDataException();
                List<String> errors = new ArrayList<String>();
                errors.add("Clinic not found");
                e.setCauses(errors);
                throw e;
            }
            user.setClinic(clinic);
            State state = stateService.getByType(StateType.ACTIVE.getName());

            user.setState(state);
            user.setUsername(email);
            UserProfile userProfile = userProfileService.getByType(UserProfileType.CLINIC.name());
            Set<UserProfile> userProfiles = new HashSet<>();
            userProfiles.add(userProfile);
            user.setUserProfiles(userProfiles);
        }
        user.setPassword(encodedPassword);
        try {
            emailService.sendPasswordMail(user.getUsername(), password, email, "password-reset",
                    locale);
        } catch (IOException e) {
            logger.error("Error while sending new password email for user email {}, " +
                    "clinic id {}, exception: {}", email, clinicId, e.getMessage());
            e.printStackTrace();
            throw new MessagingException(e.getMessage());
        }
        update(user);
    }

    @Override
	public void sendInvitationEmail(Long clinicId, String email, Locale locale)
	        throws IllegalDataException, MessagingException {
		if (clinicId == null || email == null || locale == null) {
            IllegalDataException e = new IllegalDataException();
            List<String> errors = new ArrayList<String>();
            errors.add("One or more parameters are null.");
            e.setCauses(errors);
            throw e;
        }
        User user = findByClinicId(clinicId);
        if (user != null) {
            String currentEmail = user.getEmail();
			if (!Strings.isNullOrEmpty(currentEmail) && currentEmail.equals(email)) {
			    if (user.getInvitationEmailSent()) {
                    IllegalDataException e = new IllegalDataException();
                    List<String> errors = new ArrayList<String>();
                    errors.add(
                            "Invitation email was already sent earlier.");
                    e.setCauses(errors);
                    throw e;
                }
                String password = Utils.randomString(Constants.DEFAULT_PASSWORD_LENGTH);
                String encodedPassword = hashPass(password);
                try {
                    emailService.sendInvitation(currentEmail, password,
                            locale);
                } catch (IOException e) {
                    logger.error("Error while sending invitation email for user email {}, " +
                            "clinic id {}, exception: {}", currentEmail, clinicId, e.getMessage());
                    e.printStackTrace();
                    throw new MessagingException(e.getMessage());
                }
                user.setInvitationEmailSent(true);
                user.setPassword(encodedPassword);
                update(user);
            }
			else if (!currentEmail.equals(email)) {
				IllegalDataException e = new IllegalDataException();
				List<String> errors = new ArrayList<String>();
				errors.add(
				        "Email doesn't coincide with the one in the database. Please save the clinic with new email.");
				e.setCauses(errors);
				throw e;
			}
        } else {
            IllegalDataException e = new IllegalDataException();
            List<String> errors = new ArrayList<String>();
            errors.add("Email is not set. Please set email first and save the clinic.");
            e.setCauses(errors);
            throw e;
        }
    }

    @Override
    public void generateAndSendPasswordForAnonimous(String email, Locale locale)
            throws IllegalDataException, MessagingException {
        if (email == null || "".equals(email)) {
            IllegalDataException e = new IllegalDataException();
            List<String> errors = new ArrayList<String>();
            errors.add("Email is empty.");
            e.setCauses(errors);
            throw e;
        }
        String password = Utils.randomString(Constants.DEFAULT_PASSWORD_LENGTH);
        String encodedPassword = hashPass(password);
        User user = findByEmail(email);
        if (user == null) {
            logger.warn("User with email {} not found", email);
            IllegalDataException e = new IllegalDataException("User not found");
            throw e;
        }

        user.setPassword(encodedPassword);
        try {
            emailService.sendPasswordMail(user.getUsername(), password, email, "password-reset",
                    locale);
        } catch (IOException e) {
            logger.error("Error while sending password for anonimous for user email {}, " +
                    "exception: {}", email, e.getMessage());
            e.printStackTrace();
            throw new MessagingException(e.getMessage());
        }
        update(user);
        logger.info("User with email {} is set new password and the new password send to the user's email", email);
    }

}
