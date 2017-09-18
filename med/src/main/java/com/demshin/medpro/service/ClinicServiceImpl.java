package com.demshin.medpro.service;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.temporal.ChronoField;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.demshin.medpro.dao.ClinicDao;
import com.demshin.medpro.dao.SpecialityDescriptionDao;
import com.demshin.medpro.dto.ClinicShortDTO;
import com.demshin.medpro.dto.ClinicUserDTO;
import com.demshin.medpro.dto.Results;
import com.demshin.medpro.dto.UserDTO;
import com.demshin.medpro.entities.AccountType;
import com.demshin.medpro.entities.Clinic;
import com.demshin.medpro.entities.ClinicSearchResultShort;
import com.demshin.medpro.entities.ClinicSuperuser;
import com.demshin.medpro.entities.Counters;
import com.demshin.medpro.entities.Option;
import com.demshin.medpro.entities.Review;
import com.demshin.medpro.entities.SpecialityDescription;
import com.demshin.medpro.entities.State;
import com.demshin.medpro.entities.User;
import com.demshin.medpro.entities.UserProfile;
import com.demshin.medpro.exception.IllegalDataException;
import com.demshin.medpro.util.AccountTypeEnum;
import com.demshin.medpro.util.Constants;
import com.demshin.medpro.util.RecaptchaVerifierService;
import com.demshin.medpro.util.StateType;
import com.demshin.medpro.util.UserProfileType;
import com.demshin.medpro.validation.ValidationService;

@Service
@Transactional
public class ClinicServiceImpl implements ClinicService {

    private static final Logger logger = LoggerFactory.getLogger(ClinicServiceImpl.class);

    @Autowired
    ValidationService validationService;

    @Autowired
    ClinicDao dao;

    @Autowired
    SpecialityDescriptionDao specDescDao;

    @Autowired
    UserService userService;

    @Autowired
    AccountTypeService accountTypeService;

    @Autowired
    StateService stateService;

    @Autowired
    ReviewService reviewService;

    @Autowired
    SpecialityService specialityService;

    @Autowired
    private UserProfileService userProfileService;

    @Autowired
    AWSUploadingService awsService;

    @Autowired
    CountersService countersService;

    @Autowired
    RecaptchaVerifierService recaptchaVerifierService;

    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public Clinic create(Clinic clinic) throws IllegalDataException {
        logger.info("Creating new clinic");
        List<String> errors = validateClinicFields(clinic);
        if (!errors.isEmpty()) {
            logger.warn("Found errors during clinic validation: {}", errors.toArray());
            IllegalDataException e = new IllegalDataException();
            e.setCauses(errors);
            throw e;
        }
        dao.create(clinic);
        logger.info("Created new clinic with id {}", clinic.getClinic_id());
        return clinic;
    }

    @Override
    public Clinic get(Long id) {
        logger.info("Fetching clinic with id {}", id);
        return (Clinic) dao.find(id);
    }

    @Override
    public void delete(Long id, Long changedById) throws IllegalDataException {
        logger.info("Deleting clinic with id {}", id);
        Clinic clinic = dao.findLazy(id);
        User changedBy = userService.findById(changedById);
        if (changedBy == null) {
            logger.warn("User id: {} not found; delete operation cancelled", changedById);
            IllegalDataException e = new IllegalDataException();
            throw e;
        }
        State stateDeleted = stateService.getByType(StateType.DELETED.getName());
        clinic.setState(stateDeleted);
        clinic.setChangedBy(changedBy);
        dao.update(clinic);
        logger.info("Successfully deleted clinic with id {}", id);
    }

    @Override
    public Clinic edit(Clinic clinic) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Results getClinicsByFilter(String speciality, String region, String network,
                                      int pageNumber, String order) {
        Map<String, Object> params = new HashMap<>();
        Long speciality_id = null;
        Long region_id = null;
        if (!network.equals(Constants.ALL)) {
            params.put("network", Boolean.parseBoolean(network));
        }
        if (speciality.matches("[0-9]+")) {
            speciality_id = Long.parseLong(speciality);
            params.put(Constants.PARAM_SPECIALITY_ID, speciality_id);
        }
        if (region.matches("[0-9]+")) {
            region_id = Long.parseLong(region);
            params.put(Constants.PARAM_REGION_ID, region_id);
        }

        int pageSize = Constants.PAGE_SIZE;

        List<ClinicSearchResultShort> list = dao.getForSearchByFilter(params, Constants.PAGE_SIZE, pageNumber, order);

        long count = dao.countForSearchByFilter(params);

        SpecialityDescription specialityDesc = null;

        Results results = new Results();
        results.setCurrentPage(pageNumber);
        results.setResultList(list);
        results.setTotalFound(count);
        results.setMaxPage((int) Math.ceil((count / (double) pageSize)));
        if (specialityDesc != null) {
            results.setSpecialityDescription(specialityDesc.getDescriptionText());
        }
        return results;
    }

    @Override
    public List<ClinicSearchResultShort> getAlike(Clinic clinic) {
        Map params = new HashMap<String, Object>();

        if (clinic.isNetwork()) {
            params.put("network", true);
        }

        params.put("not d.clinic_id", clinic.getClinic_id());

        return dao.getForSearchByFilter(params, 2,
                1, Constants.ORDER_BY_RATING);
    }

    @Override
    public ClinicUserDTO getClinicUser(Long clinic_id) {
        ClinicUserDTO clinicUser = new ClinicUserDTO();
        logger.info("Fetching user for clinic_id {}", clinic_id);
        User user = userService.findByClinicId(clinic_id);
        logger.info("Fetching clinic for clinic_id {}", clinic_id);

        Clinic clinic = dao.findLazy(clinic_id);
        UserDTO tempUser = new UserDTO();
        tempUser.setEmail(user.getEmail());
        tempUser.setUser_id(user.getUser_id());
		tempUser.setInvitationEmailSent(user.getInvitationEmailSent());
        clinicUser.setClinic(clinic);
        clinicUser.setUser(tempUser);
        logger.info("Returning ClinicUserDTO for clinic_id {}", clinic_id);
        return clinicUser;
    }

    private List<String> validateClinicFields(Clinic clinic) {
        logger.info("Validating clinic with the id {}", clinic.getClinic_id());
        List<String> errors = new ArrayList<>();
        errors.addAll(validationService.validateNotEmptyField(clinic.getCommercial_name(),
                "Commercial name"));
        errors.addAll(validationService.validateNotEmptyField(clinic.getAddress(), "Address"));
        errors.addAll(validationService.validateNif(clinic.getNif()));
        errors.addAll(validationService.validateNotEmptyField(clinic.getSchedule(), "Schedule"));
        errors.addAll(validationService.validateEmail(clinic.getEmail()));
        errors.addAll(validationService.validatePhone(clinic.getPhone()));

        if (clinic.getSpecialities() == null || clinic.getSpecialities().isEmpty()) {
            errors.add("Specialities list cannot be empty.");
        }

        logger.info("Returning errors list size {} after validating clinic with the id {}",
                errors.size(), clinic.getClinic_id());
        return errors;
    }

    private List<String> validateUserFields(UserDTO userDTO, User currentUser, boolean isAdmin) {
        List<String> errors = new ArrayList<>();
        Long user_id = userDTO.getUser_id();
        boolean userChanged = false;
        if (isAdmin) {
            errors.addAll(validationService.validateEmail(userDTO.getEmail()));
            if (errors.isEmpty()) {
                User user = userService.findByEmail(userDTO.getEmail());
                if (user != null && user_id != user.getUser_id()) {
                    errors.add(String.format("User with email %s already exists.",
                            userDTO.getEmail()));
                }
            }
            return errors;
        }

        if (user_id == null) {
            logger.info("Validating new user");
            errors.addAll(validationService.validateEmail(userDTO.getEmail()));
            if (errors.isEmpty()) {
                User user = userService.findByEmail(userDTO.getEmail());
                if (user != null) {
                    errors.add(String.format("User with email %s already exists.",
                            userDTO.getEmail()));
                }
            }
            errors.addAll(validationService.validatePassword(userDTO.getPasswordNew()));
            logger.info("Returning errors list size {} after validating new user", errors.size());
        } else {
            logger.info("Validating user with the id {}", user_id);
            if (!currentUser.getEmail().equals(userDTO.getEmail())) {
                userChanged = true;
                errors.addAll(validationService.validateEmail(userDTO.getEmail()));
            }
            if (userDTO.getPasswordNew() != null && !"".equals(userDTO.getPasswordNew())) {
                userChanged = true;
                errors.addAll(validationService.validatePassword(userDTO.getPasswordNew()));
            }
            if (userChanged) {
                String enteredPassword = userDTO.getCurrentPassword();
                if (enteredPassword == null || "".equals(enteredPassword)) {
                    errors.add("Please enter current password to change current login information");
                } else {
                    if (!passwordEncoder.matches(enteredPassword, currentUser.getPassword())) {
                        errors.add(
                                "Entered current password doesn't match current user's password");
                    }
                }
            }
            logger.info("Returning errors list size {} after validating user with id",
                    errors.size(), user_id);
        }
        return errors;

    }

    @Override
    public Clinic saveClinicUser(ClinicUserDTO dto, UserDetails userDetails, boolean isAdmin)
            throws IllegalDataException {
        Clinic clinicChanged = dto.getClinic();
        List<String> errors = new ArrayList<>();

        // If a non-admin user tries to alter a clinic which is not the one they
        // are associated with, throw an exception.
        if (!isAdmin && userDetails != null
                && !((User) userDetails).getClinic().getClinic_id()
                .equals(clinicChanged.getClinic_id())) {
            errors.add("User is not authorized");
            logger.info("Saving existing clinic with id {} not authorized for user {}",
                    clinicChanged.getClinic_id(), userDetails.getUsername());
            IllegalDataException e = new IllegalDataException();
            e.setCauses(errors);
            throw e;
        }
        // If an anonimous user tries to change any existing clinic, throw an
        // exception.
        if (userDetails == null && clinicChanged.getClinic_id() != null) {
            errors.add("User is not authorized");
            logger.info("Saving existing clinic with id {} not authorized for anonimous user",
                    clinicChanged.getClinic_id());
            IllegalDataException e = new IllegalDataException();
            e.setCauses(errors);
            throw e;
        }

        if (clinicChanged == null) {
            errors.add("Clinic is null");
        } else {
            errors.addAll(validateClinicFields(clinicChanged));
        }

        UserDTO userDTO = dto.getUser();
        User user = new User();

        if (userDTO == null) {
            errors.add("User is null");
        } else {
            Long userId = userDTO.getUser_id();
            if (userId != null) {
                user = userService.findById(userDTO.getUser_id());
            }

            errors.addAll(validateUserFields(userDTO, user, isAdmin));
        }

        if (!errors.isEmpty()) {
            logger.info("Found errors during ClinicUserDTO validation: {}", errors.toArray());
            IllegalDataException e = new IllegalDataException();
            e.setCauses(errors);
            throw e;
        }
        AccountType accountType = null;
        if (clinicChanged.getImageBase64() != null && !clinicChanged.getImageBase64().isEmpty()) {
            String imageKey;
            String imageBase64 = clinicChanged.getImageBase64();
            try {
                imageKey = awsService.upload(imageBase64);
                clinicChanged.setImage(imageKey);
            } catch (IOException e) {
                logger.info("Error saving image {} for clinic",
                        imageBase64.substring(0, Math.max(100, imageBase64.length())));
                errors.add("Error saving image for clinic.");
                IllegalDataException ie = new IllegalDataException();
                ie.setCauses(errors);
                throw ie;
            }

        }
        if (clinicChanged.getClinic_id() == null) {
            if (userDetails == null) {
                logger.info("Saving new clinic registered by anonimous user");
                user.setPassword(passwordEncoder.encode(userDTO.getPasswordNew()));

            } else {
                logger.info("Saving new clinic registered by user {} ", userDetails.getUsername());
                // Setting account type to requested by admin.
                AccountType requestedAccountType = clinicChanged.getAccountType();
                if (requestedAccountType != null && requestedAccountType.getId() != null) {
                    accountType = accountTypeService.findById(requestedAccountType.getId());
                    LocalDate paidTill = LocalDate.now();
                    clinicChanged.setPaidTill(Date.from(
                            paidTill.plusMonths(1).atStartOfDay(ZoneId.of("UTC")).toInstant()));
                }
            }

            if (accountType == null) {
                // Setting account type to default free account if not set
                // before.
                accountType = accountTypeService.findByName(AccountTypeEnum.FREE.getName());
                SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                try {
                    clinicChanged.setPaidTill(formatter.parse("2036-12-31"));
                } catch (ParseException e) {
                    logger.info("Error parsing default date 2036-12-31");
                }
            }

            State newUserState = stateService.getByType(StateType.ACTIVE.getName());
            State newClinicState = stateService.getByType(StateType.INACTIVE.getName());

            UserProfile userProfile = userProfileService.getByType(UserProfileType.CLINIC.name());
            Set<UserProfile> userProfiles = new HashSet<>();
            userProfiles.add(userProfile);
            user.setUserProfiles(userProfiles);

            user.setEmail(userDTO.getEmail());
            user.setUsername(userDTO.getEmail());
            user.setState(newUserState);
            user = userService.update(user);
            clinicChanged.setState(newClinicState);

            clinicChanged.setCreatedBy(user);
            clinicChanged.setChangedBy(user);

            clinicChanged.setChanged(new Date());

            clinicChanged.setAccountType(accountType);
            clinicChanged = (Clinic) dao.update(clinicChanged);
            user.setClinic(clinicChanged);
            user = userService.update(user);
            logger.info("Saved new clinic, new id {} ", clinicChanged.getClinic_id());
        } else {
            logger.info("Saving existing clinic with the id {}", clinicChanged.getClinic_id());
            User changedBy = (User) userService.loadUserByUsername(userDetails.getUsername());
            user.setEmail(userDTO.getEmail());
            if (userDTO.getPasswordNew() != null && !"".equals(userDTO.getPasswordNew())) {
                user.setPassword(passwordEncoder.encode(userDTO.getPasswordNew()));
            }
            userService.update(user);

            Clinic existingClinic = (Clinic) dao.find(clinicChanged.getClinic_id());
            copyClinic(existingClinic, clinicChanged);

            State newState = null;
            if (!StateType.ACTIVE.getName().equals(clinicChanged.getState().getType())) {
                newState = stateService.getByType(StateType.INACTIVE.getName());
            } else {
                newState = stateService.getByType(StateType.ACTIVE.getName());
            }
            existingClinic.setState(newState);
            existingClinic.setChangedBy(changedBy);
            existingClinic.setChanged(new Date());
            clinicChanged = (Clinic) dao.update(existingClinic);
            logger.info("Clinic and user updated, clinic id {}, user id {}",
                    clinicChanged.getClinic_id(), userDTO.getUser_id());
        }
        return clinicChanged;
    }

    @Override
    public Clinic createClinicUser(ClinicUserDTO dto, UserDetails userDetails, boolean isAdmin)
            throws IllegalDataException {
        Clinic clinicChanged = dto.getClinic();
        List<String> errors = new ArrayList<>();

        if (clinicChanged == null) {
            errors.add("Clinic is null");
            IllegalDataException e = new IllegalDataException();
            e.setCauses(errors);
            throw e;
        } else {
            errors.addAll(validateClinicFields(clinicChanged));
        }

        // If a user tries to alter a clinic using this method, throw an
        // exception.
        if (clinicChanged.getClinic_id() != null) {
            logger.info("Saving existing clinic with id {} not authorized for user {}",
                    clinicChanged.getClinic_id(), userDetails.getUsername());
            IllegalDataException e = new IllegalDataException();
            e.setCauses(errors);
            throw e;
        }

        UserDTO userDTO = dto.getUser();
        User user = new User();

        if (userDTO == null) {
            errors.add("User is null");
        } else {
            errors.addAll(validateUserFields(userDTO, user, isAdmin));
        }

        if (!isAdmin) {
            try {
                if (!recaptchaVerifierService.verifyRecaptchaResponse(userDTO.getRecaptchaResponse())) {
                    errors.add("Recaptcha test didn't pass.");
                }
            } catch (IOException e) {
                logger.info("Error validating recaptcha response.");
                errors.add("Recaptcha test didn't pass.");
            }
        }

        if (!errors.isEmpty()) {
            logger.info("Found errors during ClinicUserDTO validation: {}", errors.toArray());
            IllegalDataException e = new IllegalDataException();
            e.setCauses(errors);
            throw e;
        }

        if (clinicChanged.getImageBase64() != null && !clinicChanged.getImageBase64().isEmpty()) {
            String imageKey;
            String imageBase64 = clinicChanged.getImageBase64();
            try {
                imageKey = awsService.upload(imageBase64);
                clinicChanged.setImage(imageKey);
            } catch (IOException e) {
                logger.info("Error saving image {} for clinic",
                        imageBase64.substring(0, Math.max(100, imageBase64.length())));
                errors.add("Error saving image for clinic.");
                IllegalDataException ie = new IllegalDataException();
                ie.setCauses(errors);
                throw ie;
            }

        }

        AccountType accountType = null;

        if (userDetails == null) {
            logger.info("Saving new clinic registered by anonimous user");
            user.setPassword(passwordEncoder.encode(userDTO.getPasswordNew()));
        } else if (isAdmin) {
            logger.info("Saving new clinic registered by user {} ", userDetails.getUsername());
            // Setting account type to requested by admin.
            AccountType requestedAccountType = clinicChanged.getAccountType();
            if (requestedAccountType != null && requestedAccountType.getId() != null) {
                accountType = accountTypeService.findById(requestedAccountType.getId());
                LocalDate paidTill = LocalDate.now();
                clinicChanged.setPaidTill(Date
                        .from(paidTill.plusMonths(1).atStartOfDay(ZoneId.of("UTC")).toInstant()));
            }
        } else {
            IllegalDataException ie = new IllegalDataException();
            ie.addCause("Saving new clinic by registered user of other clinic not allowed.");
            throw ie;
        }

        if (accountType == null) {
            // Setting account type to default free account if not set
            // before.
            accountType = accountTypeService.findByName(AccountTypeEnum.FREE.getName());
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
            try {
                clinicChanged.setPaidTill(formatter.parse("2036-12-31"));
            } catch (ParseException e) {
                logger.info("Error parsing default date 2036-12-31");
            }
        }

        State newUserState = stateService.getByType(StateType.ACTIVE.getName());
        State newClinicState = stateService.getByType(StateType.INACTIVE.getName());

        UserProfile userProfile = userProfileService.getByType(UserProfileType.CLINIC.name());
        Set<UserProfile> userProfiles = new HashSet<>();
        userProfiles.add(userProfile);
        user.setUserProfiles(userProfiles);

        user.setEmail(userDTO.getEmail());
        user.setUsername(userDTO.getEmail());
        user.setState(newUserState);
        user = userService.update(user);
        clinicChanged.setState(newClinicState);

        if (userDetails == null) {
            clinicChanged.setCreatedBy(user);
            clinicChanged.setChangedBy(user);
        } else {
            clinicChanged.setCreatedBy((User) userDetails);
            clinicChanged.setChangedBy((User) userDetails);
        }

        clinicChanged.setChanged(new Date());

        clinicChanged.setAccountType(accountType);
        clinicChanged = (Clinic) dao.update(clinicChanged);
        user.setClinic(clinicChanged);
        user = userService.update(user);
        logger.info("Saved new clinic, new id {} ", clinicChanged.getClinic_id());

        Counters counters = countersService.get();
        counters.incrementClinicNumber();
        countersService.save(counters);

        return clinicChanged;

    }

    private void copyClinic(Clinic existing, Clinic changed) {
        existing.setAddress(changed.getAddress());
        existing.setCae(changed.getCae());
        existing.setCommercial_name(changed.getCommercial_name());
        existing.setDescription(changed.getDescription());
        existing.setEmail(changed.getEmail());
        existing.setImage(changed.getImage());
        existing.setInsuranceCompanies(changed.getInsuranceCompanies());
        existing.setNetwork(changed.isNetwork());
        existing.setNif(changed.getNif());
        existing.setPhone(changed.getPhone());
        existing.setSpecialities(changed.getSpecialities());
        existing.setSchedule(changed.getSchedule());
        existing.setWeb(changed.getWeb());
    }

    @Override
    public Map<String, Object> getListForSuperuser(Long clinicId, Long specialityId, Long regionId,
                                                   Long accountTypeId, String state, String createdBy, String inactiveForLast10Days,
                                                   String editedProfile, String visitedProfile, String paidPackage, String orderBy,
                                                   int pageNumber, String beginning, String end) {

        Map params = new HashMap<String, Object>();

        if (specialityId > 0) {
            params.put(Constants.PARAM_SPECIALITY_ID, specialityId);
        }
        if (clinicId > 0) {
            params.put(Constants.PARAM_CLINIC_ID, clinicId);
        }
        if (regionId > 0) {
            params.put(Constants.PARAM_REGION_ID, regionId);
        }
        if (accountTypeId > 0) {
            params.put(Constants.PARAM_ACCOUNT_TYPE_ID, accountTypeId);
        }
        if (!beginning.equals(Constants.ALL) && !end.equals(Constants.ALL)) {
            params.put(Constants.PARAM_BEGINNING, beginning);
            params.put(Constants.PARAM_END, end);
        }
        if (!createdBy.equals(Constants.ALL)) {
            params.put(Constants.PARAM_CREATED_BY_USER, createdBy);
        }
        if (inactiveForLast10Days.equals(Constants.TRUE)) {
            params.put(Constants.PARAM_INACTIVE_FOR_10_DAYS, true);
        }
        if (visitedProfile.equals(Constants.FALSE)) {
            params.put(Constants.PARAM_VISITED_PROFILE, false);
        } else if (visitedProfile.equals(Constants.TRUE)) {
            params.put(Constants.PARAM_VISITED_PROFILE, true);
        }
        if (editedProfile.equals(Constants.TRUE)) {
            params.put(Constants.PARAM_EDITED_PROFILE, true);
        }

        params.put(Constants.PARAM_PAGE_NUMBER, pageNumber);
        params.put(Constants.PARAM_PAGE_SIZE, Constants.PAGE_SIZE);
        params.put(Constants.PARAM_STATE, state);
        params.put(Constants.PARAM_ORDER_BY, orderBy);
        Map<String, Object> results = new HashMap<>();
        long counter = dao.countForSuperuser(new HashMap<String, Object>(params));
        int maxPage = (int) Math.ceil((counter / (double) Constants.PAGE_SIZE));
        results.put("maxPage", maxPage);
        results.put("resultSet", dao.getListForSuperuser(params));
        results.put("currentPage", pageNumber);
        return results;
    }

    @Override
    public void changePackage(long id, Long changedById, long accountTypeId, String validity)
            throws IllegalDataException {
        logger.info("Changing to accounttype {} with validity {} clinic id {} by user id {}",
                accountTypeId, validity, id, changedById);
        Clinic clinic = dao.findLazy(id);
        User changedBy = userService.findById(changedById);
        if (changedBy == null) {
            logger.warn("User id: {} not found; changing accounttype operation cancelled",
                    changedById);
            IllegalDataException e = new IllegalDataException();
            throw e;
        }
        AccountType accountType = accountTypeService.findById(accountTypeId);
        if (accountType == null) {
            logger.warn("Accounttype id: {} not found; changing accounttype operation cancelled",
                    accountTypeId);
            IllegalDataException e = new IllegalDataException();
            throw e;
        }
        DateTimeFormatter formatter = new DateTimeFormatterBuilder()
                .appendPattern("MM/dd/yyyy")
                .parseDefaulting(ChronoField.HOUR_OF_DAY, 0)
                .parseDefaulting(ChronoField.MINUTE_OF_HOUR, 0)
                .parseDefaulting(ChronoField.SECOND_OF_MINUTE, 0).toFormatter();
        LocalDate dateTime = LocalDate.parse(validity, formatter);
        clinic.setPaidTill(Date.from(dateTime.atStartOfDay(ZoneId.of("UTC")).toInstant()));
        clinic.setAccountType(accountType);
        clinic.setChangedBy(changedBy);
        dao.update(clinic);
        logger.info("Successfully changed accounttype for clinic with id {}", id);
    }

    @Override
    public void changeRatingAndReviewNumber(Long clinicId, int rating, int reviewNumber)
            throws IllegalDataException {
        logger.info("Changing rating to {} and review number to {} for clinic with id {}", rating, reviewNumber, clinicId);
        Clinic clinic = dao.findLazy(clinicId);

        clinic.setRating(rating);
        clinic.setReviewsNumber(reviewNumber);
        dao.update(clinic);
        logger.info("Successfully changed rating and reviewNumber for clinic with id {}", clinicId);
    }

    @Override
    public List<Option> getClinicNames(String input) {
        List<ClinicSuperuser> clinics = dao.getByName(input);
        List<Option> options = new ArrayList<>();
        Set<String> names = new HashSet<>();
        for (ClinicSuperuser clinic : clinics) {
            String name = clinic.getCommercial_name();
            if (!names.contains(name)) {
                options.add(new Option(name, name));
                names.add(name);
            }
        }
        return options;
    }

    @Override
    public void update(Clinic clinic) {
        dao.update(clinic);
    }

    /**
     * Returns ClinicDTO for showing details to user. Includes only fields
     * needed for showing + reviews list.
     */
    @Override
    public ClinicShortDTO getIncomplete(Long id) {
        logger.info("Fetching incomplete clinic with id {}", id);
        Clinic clinic = (Clinic) dao.find(id);
        if (clinic == null) {
            return null;
        }
        ClinicShortDTO result = new ClinicShortDTO();
        result.setClinic_id(clinic.getClinic_id());
        result.setCommercial_name(clinic.getCommercial_name());
        result.setAddress(clinic.getAddress());
        result.setDescription(clinic.getDescription());
        result.setSchedule(clinic.getSchedule());
        result.setEmail(clinic.getEmail());
        result.setPhone(clinic.getPhone());
        result.setImage(clinic.getImage());
        // result.setInsuranceCompanies(clinic.getInsuranceCompanies());
        // result.setDiscounts(clinic.getDiscounts());
        result.setNetwork(clinic.isNetwork());
        result.setRating(clinic.getRating());
        result.setRegions(clinic.getRegions());
        result.setReviewsNumber(clinic.getReviewsNumber());
        List<Review> reviews = reviewService.getByClinicIdI(id);
        result.setReviews(reviews);
        result.setSpecialities(clinic.getSpecialities());

        return result;
    }

}
