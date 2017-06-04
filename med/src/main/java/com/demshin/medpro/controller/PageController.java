package com.demshin.medpro.controller;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.mail.MessagingException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.demshin.medpro.entities.*;
import com.demshin.medpro.service.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.NoHandlerFoundException;

import com.demshin.medpro.dto.DoctorProfileDTO;
import com.demshin.medpro.dto.InitialState;
import com.demshin.medpro.dto.Results;
import com.demshin.medpro.exception.IllegalDataException;
import com.demshin.medpro.util.Constants;
import com.demshin.medpro.util.Paginator;
import com.demshin.medpro.util.Utils;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.hibernate4.Hibernate4Module;

@Controller
public class PageController {
    private static final Logger logger = LoggerFactory.getLogger(PageController.class);
    private static final ObjectMapper mapper = new ObjectMapper()
            .registerModule(new Hibernate4Module());

    @Autowired
    CountersService countersService;

    @Autowired
    SpecialityService specService;

    @Autowired
    DistrictService distService;

    @Autowired
    DoctorService docService;

    @Autowired
    ReviewService reviewService;

    @Autowired
    ClinicService clinService;

    @Autowired
    ClinicSimilarService clinicSimilarService;

    @Autowired
    DoctorSimilarService doctorShortService;

    @Autowired
    DoctorProfileService doctorProfileService;

    @Autowired
    AppointmentService appointmentService;

    @Autowired
    DiscountService discountService;

    @Autowired
    UserService userService;

    @Autowired
    EnvironmentVariablesAndProperties environmentVariablesAndProperties;

    @ModelAttribute("specialities")
    public List<Speciality> prepareSpecialitiesList() {
        return specService.getAll();
    }

    @ModelAttribute("districts")
    public List<District> prepareDistrictsList() {
        return distService.getAll();
    }

    @ModelAttribute("counters")
    public Counters prepareCounters() {
        return countersService.get();
    }

    @RequestMapping(value = "/clinic_administration/*", method = RequestMethod.GET)
    public String showClinicAdmin(Locale locale, Model model) throws JsonProcessingException {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            Collection<? extends GrantedAuthority> authorities = ((UserDetails) principal)
                    .getAuthorities();
            boolean isClinic = false;
            for (GrantedAuthority grantedAuthority : authorities) {
                if (grantedAuthority.getAuthority().equals("ROLE_CLINIC")) {
                    isClinic = true;
                    break;
                }
            }
            if (isClinic) {
                logger.info("Welcome to clinic admin panel!");
                model.addAttribute("deployment", environmentVariablesAndProperties.getDeployment());
                model.addAttribute("cssFolder", environmentVariablesAndProperties.getCssFolder());
                model.addAttribute("jsFolder", environmentVariablesAndProperties.getJsFolder());
                model.addAttribute("picFolder",
                        environmentVariablesAndProperties.getServiceImagesFolder());
                return "admin_panel";
            } else {
                logger.info("Not authorized to access clinic admin page!");
                return "redirect:/login";
            }
        } else {
            logger.warn("Principal is anonimous, not autorized to access clinic admin page");
            return "redirect:/login";
        }
    }

    @RequestMapping(value = "/superuser_administration/*", method = RequestMethod.GET)
    public String showSuperUserAdmin(Locale locale, Model model) throws JsonProcessingException {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            Collection<? extends GrantedAuthority> authorities = ((UserDetails) principal)
                    .getAuthorities();
            boolean isAdmin = false;
            for (GrantedAuthority grantedAuthority : authorities) {
                if (grantedAuthority.getAuthority().equals("ROLE_ADMIN")) {
                    isAdmin = true;
                    break;
                }
            }
            if (isAdmin) {
                logger.info("Welcome to superuser admin panel!");
                model.addAttribute("deployment", environmentVariablesAndProperties.getDeployment());
                model.addAttribute("cssFolder", environmentVariablesAndProperties.getCssFolder());
                model.addAttribute("jsFolder", environmentVariablesAndProperties.getJsFolder());
                model.addAttribute("picFolder",
                        environmentVariablesAndProperties.getServiceImagesFolder());
                return "superuser_panel";
            } else {
                logger.info("Not authorized to access superuser admin page!");
                return "redirect:/login";
            }
        } else {
            logger.warn("Principal is anonimous, not autorized to access superuser admin page");
            return "redirect:/login";
        }
    }

    @RequestMapping(value = "/", method = RequestMethod.GET)
    public String showIndex(Locale locale, Model model) throws JsonProcessingException {
        logger.info("Welcome home! The client locale is {}.", locale);
        InitialState initialState = new InitialState();
        initialState.setDoctors(new Results());
        initialState.setClinics(new Results());
        initialState.setDiscounts(new Results());
        initialState.setHome(Constants.ALL);
        initialState.setKids(Constants.ALL);
        initialState.setOrderBy("rating");
        initialState.setNetwork(Constants.ALL);
        initialState.setRegionId(Constants.ALL);
        initialState.setSpecialityId(Constants.ALL);
        initialState.setSearchType("doctors");
        initialState.setOptionsReg(new ArrayList());
        initialState.setOptionsSpec(new ArrayList());
        initialState.setDoctor(new Doctor(new ArrayList(), new HashSet(), new HashSet()));
        initialState.setClinic(new Clinic(new HashSet(), new HashSet(), new HashSet()));
        initialState.setClindocs(new ArrayList<Doctor>());
        String stringInitState = "";
        try {
            stringInitState = mapper.writeValueAsString(initialState);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        model.addAttribute("deployment", environmentVariablesAndProperties.getDeployment());
        model.addAttribute("cssFolder", environmentVariablesAndProperties.getCssFolder());
        model.addAttribute("jsFolder", environmentVariablesAndProperties.getJsFolder());
        model.addAttribute("picFolder", environmentVariablesAndProperties.getServiceImagesFolder());

        model.addAttribute("stringInitState", stringInitState);
        return "index";
    }

    @RequestMapping(value = "/login", method = {RequestMethod.GET, RequestMethod.POST})
    public String showLogin(Locale locale, Model model) throws JsonProcessingException {
        logger.info("Welcome to login! The client locale is {}.", locale);
        model.addAttribute("deployment", environmentVariablesAndProperties.getDeployment());
        model.addAttribute("cssFolder", environmentVariablesAndProperties.getCssFolder());
        model.addAttribute("jsFolder", environmentVariablesAndProperties.getJsFolder());
        model.addAttribute("picFolder", environmentVariablesAndProperties.getServiceImagesFolder());
        return "login";
    }

    @RequestMapping(value = "/logout", method = RequestMethod.GET)
    public String logoutPage(HttpServletRequest request, HttpServletResponse response) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null) {
            new SecurityContextLogoutHandler().logout(request, response, auth);
        }
        return "redirect:/login?logout";// You can redirect wherever you want,
        // but generally it's a good practice to
        // show login screen again.
    }

    @RequestMapping(value = "/recoverpassword", method = RequestMethod.GET)
    public String recoverPassword(Model model,
                                  Locale locale) {
        model.addAttribute("deployment", environmentVariablesAndProperties.getDeployment());
        model.addAttribute("cssFolder", environmentVariablesAndProperties.getCssFolder());
        model.addAttribute("jsFolder", environmentVariablesAndProperties.getJsFolder());
        model.addAttribute("picFolder", environmentVariablesAndProperties.getServiceImagesFolder());
        return "recover_password";
    }

    @RequestMapping(value = "/recoverpassword", method = RequestMethod.POST, produces = {
            "application/json"})
    public String sendMailWithPassword(Model model,
                                       @RequestParam(value = "email", defaultValue = "") String email, Locale locale) {
        logger.info("Password reset for email {} requested by anonimous.", email);
        model.addAttribute("deployment", environmentVariablesAndProperties.getDeployment());
        model.addAttribute("cssFolder", environmentVariablesAndProperties.getCssFolder());
        model.addAttribute("jsFolder", environmentVariablesAndProperties.getJsFolder());
        model.addAttribute("picFolder", environmentVariablesAndProperties.getServiceImagesFolder());
        try {
            userService.generateAndSendPasswordForAnonimous(email, locale);
            logger.info("Password reset successful for email {} requested by anonimous", email);
        } catch (IllegalDataException e) {
            e.printStackTrace();
        } catch (MessagingException e) {
            e.printStackTrace();
        }
        return "password_recovery_result";
    }

    @RequestMapping(value = "/schedule/{doctor_id}", method = RequestMethod.GET)
    public String showDoctor(Locale locale, Model model,
                             @PathVariable("doctor_id") String doctor_id) throws JsonProcessingException {
        Doctor doctor = docService.get(Long.parseLong(doctor_id));
        String stringInitState = "";
        try {
            stringInitState = mapper.writeValueAsString(doctor);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        modelIncludeFolderVariables(model);

        model.addAttribute("stringInitState", stringInitState);

        return "schedule";
    }

    @RequestMapping(value = "/register", method = RequestMethod.GET)
    public String register(Locale locale, Model model) throws JsonProcessingException {
        return showIndex(locale, model);
    }

    @RequestMapping(value = "/about", method = RequestMethod.GET)
    public String about(Locale locale, Model model) {
        modelIncludeFolderVariables(model);
        return "about";
    }

    @RequestMapping(value = "/faq", method = RequestMethod.GET)
    public String faq(Locale locale, Model model) {
        modelIncludeFolderVariables(model);
        return "faq";
    }

    @RequestMapping(value = "/terms", method = RequestMethod.GET)
    public String terms(Locale locale, Model model) {
        modelIncludeFolderVariables(model);
        return "terms";
    }

    @RequestMapping(value = "/prices", method = RequestMethod.GET)
    public String prices(Locale locale, Model model) {
        modelIncludeFolderVariables(model);
        return "prices";
    }

    private void modelIncludeFolderVariables(Model model) {
        model.addAttribute("deployment", environmentVariablesAndProperties.getDeployment());
        model.addAttribute("cssFolder", environmentVariablesAndProperties.getCssFolder());
        model.addAttribute("jsFolder", environmentVariablesAndProperties.getJsFolder());
        model.addAttribute("picFolder", environmentVariablesAndProperties.getServiceImagesFolder());
    }

    @RequestMapping(value = "/search/doctors", method = RequestMethod.GET)
    public String showDoctorsBySpecialityAndRegion(Locale locale, Model model,
                                                   @RequestParam(value = "speciality", defaultValue = "all") String speciality_id,
                                                   @RequestParam(value = "region", defaultValue = "all") String region_id,
                                                   @RequestParam(value = "kids", defaultValue = "all") String kids,
                                                   @RequestParam(value = "home", defaultValue = "all") String home,
                                                   @RequestParam(value = "page", defaultValue = "1") int page,
                                                   @RequestParam(value = "orderBy", defaultValue = "rating") String orderBy) {
        Results results = docService.getDoctorsByFilter(speciality_id, region_id, kids, home,
                Constants.PAGE_SIZE, page, orderBy);
        model.addAttribute("doctors", results);
        InitialState initialState = new InitialState();
        initialState.setDoctors(results);
        initialState.setClinics(new Results());
        initialState.setHome(home);
        initialState.setKids(kids);
        initialState.setOrderBy(orderBy);
        initialState.setNetwork(Constants.ALL);
        initialState.setRegionId(region_id);
        initialState.setSpecialityId(speciality_id);
        initialState.setSearchType("doctors");
        initialState.setOptionsReg(new ArrayList());
        initialState.setOptionsSpec(new ArrayList());
        if (speciality_id.matches("[0-9]+")) {
            String specName = specService.get(Long.parseLong(speciality_id)).getSpecName();
            model.addAttribute("specName", specName);
            initialState.setSpecName(specName);
        }
        String stringInitState = "";
        try {
            stringInitState = mapper.writeValueAsString(initialState);
        } catch (JsonProcessingException e) {
            logger.error("Error serializing state: {}", initialState);
        }

        model.addAttribute("deployment", environmentVariablesAndProperties.getDeployment());
        model.addAttribute("cssFolder", environmentVariablesAndProperties.getCssFolder());
        model.addAttribute("jsFolder", environmentVariablesAndProperties.getJsFolder());
        model.addAttribute("picFolder", environmentVariablesAndProperties.getServiceImagesFolder());
        model.addAttribute("userImagesFolder",
                environmentVariablesAndProperties.getUserImagesFolder());

        model.addAttribute("pages", Paginator.paginate(page, results.getMaxPage()));
        model.addAttribute("stringInitState", stringInitState);
        model.addAttribute("initialState", initialState);
        return "doctors";
    }

    @RequestMapping(value = "/search/clinics", method = RequestMethod.GET)
    public String showClinicsBySpecialityAndRegion(Locale locale, Model model,
                                                   @RequestParam(value = "speciality", defaultValue = "all") String speciality_id,
                                                   @RequestParam(value = "region", defaultValue = "all") String region_id,
                                                   @RequestParam(value = "network", defaultValue = "all") String network,
                                                   @RequestParam(value = "page", defaultValue = "1") int page,
                                                   @RequestParam(value = "orderBy", defaultValue = "rating") String orderBy) {
        Results results = clinService.getClinicsByFilter(speciality_id, region_id, network, page,
                orderBy);
        model.addAttribute("clinics", results);
        InitialState initialState = new InitialState();
        initialState.setDoctors(new Results());
        initialState.setClinics(results);
        initialState.setHome(Constants.ALL);
        initialState.setKids(Constants.ALL);
        initialState.setOrderBy(orderBy);
        initialState.setNetwork(network);
        initialState.setRegionId(region_id);
        initialState.setSpecialityId(speciality_id);
        initialState.setSearchType("clinics");
        initialState.setOptionsReg(new ArrayList());
        initialState.setOptionsSpec(new ArrayList());
        if (speciality_id.matches("[0-9]+")) {
            String specName = specService.get(Long.parseLong(speciality_id)).getSpecName();
            model.addAttribute("specName", specName);
            initialState.setSpecName(specName);
        }
        // ObjectMapper mapper = new ObjectMapper();
        // // Registering Hibernate4Module to support lazy objects
        // mapper.registerModule(new Hibernate4Module());
        String stringInitState = "";
        try {
            stringInitState = mapper.writeValueAsString(initialState);
        } catch (JsonProcessingException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        model.addAttribute("deployment", environmentVariablesAndProperties.getDeployment());
        model.addAttribute("cssFolder", environmentVariablesAndProperties.getCssFolder());
        model.addAttribute("jsFolder", environmentVariablesAndProperties.getJsFolder());
        model.addAttribute("picFolder", environmentVariablesAndProperties.getServiceImagesFolder());

        model.addAttribute("pages", Paginator.paginate(page, results.getMaxPage()));
        model.addAttribute("stringInitState", stringInitState);
        model.addAttribute("initialState", initialState);
        return "clinics";
    }

    @RequestMapping(value = "/search/discounts", method = RequestMethod.GET)
    public String showDiscountsBySpecialityAndRegion(Locale locale, Model model,
                                                     @RequestParam(value = "speciality", defaultValue = "all") String speciality_id,
                                                     @RequestParam(value = "region", defaultValue = "all") String region_id,
                                                     @RequestParam(value = "page", defaultValue = "1") int page) {
        Long specialityId = -1L;
        InitialState initialState = new InitialState();
        if (speciality_id.matches("[0-9]+")) {
            specialityId = Long.parseLong(speciality_id);
            String specName = specService.get(Long.parseLong(speciality_id)).getSpecName();
            model.addAttribute("specName", specName);
            initialState.setSpecName(specName);
        }
        Map<String, Object> discounts = discountService.getByFilter(-1L, specialityId, Constants.ALL,
                Constants.ALL, Constants.ALL, Constants.ALL, page);
        model.addAttribute("discounts", discounts.get("resultSet"));

        initialState.setDoctors(new Results());
        initialState.setClinics(new Results());
        initialState.setHome(Constants.ALL);
        initialState.setKids(Constants.ALL);
        initialState.setOrderBy(Constants.ALL);
        initialState.setNetwork(Constants.ALL);
        initialState.setRegionId(region_id);
        initialState.setSpecialityId(speciality_id);
        initialState.setSearchType("discounts");
        initialState.setOptionsReg(new ArrayList());
        initialState.setOptionsSpec(new ArrayList());
        // ObjectMapper mapper = new ObjectMapper();
        // // Registering Hibernate4Module to support lazy objects
        // mapper.registerModule(new Hibernate4Module());
        String stringInitState = "";
        try {
            stringInitState = mapper.writeValueAsString(initialState);
        } catch (JsonProcessingException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        model.addAttribute("deployment", environmentVariablesAndProperties.getDeployment());
        model.addAttribute("cssFolder", environmentVariablesAndProperties.getCssFolder());
        model.addAttribute("jsFolder", environmentVariablesAndProperties.getJsFolder());
        model.addAttribute("picFolder", environmentVariablesAndProperties.getServiceImagesFolder());

        model.addAttribute("pages", Paginator.paginate(page, (Integer) discounts.get("maxPage")));
        model.addAttribute("stringInitState", stringInitState);
        model.addAttribute("initialState", initialState);
        return "discounts";
    }

    @RequestMapping(value = "/doctors/{doctor_id}", method = RequestMethod.GET)
    public String showDoctor(Locale locale, Model model,
                             @PathVariable("doctor_id") String doctor_id,
                             @RequestParam(value = "speciality", defaultValue = "all") String speciality_id,
                             @RequestParam(value = "region", defaultValue = "all") String region_id) {
        Doctor doctor = null;
        logger.info("Welcome home! The client locale is {}.", locale);
        if (doctor_id.matches("[0-9]+")) {
            doctor = docService.get(Long.parseLong(doctor_id));
            model.addAttribute("person", doctor);
        }
        InitialState initialState = new InitialState();
        if (speciality_id.matches("[0-9]+")) {
            String specName = specService.get(Long.parseLong(speciality_id)).getSpecName();
            model.addAttribute("specName", specName);
            initialState.setSpecName(specName);
        }
        initialState.setDoctors(new Results());
        initialState.setHome(Constants.ALL);
        initialState.setKids(Constants.ALL);
        initialState.setNetwork(Constants.ALL);
        initialState.setRegionId(region_id);
        initialState.setSpecialityId(speciality_id);
        initialState.setSearchType("doctors");
        initialState.setHome(Constants.ALL);
        initialState.setKids(Constants.ALL);
        initialState.setOptionsReg(new ArrayList());
        initialState.setOptionsSpec(new ArrayList());
        initialState.setDoctor(doctor);
        List<DoctorSimilar> similars = doctorShortService.getAlike(doctor);
        model.addAttribute("similars", similars);
        initialState.setSimilars(similars);
        String stringInitState = "";
        try {
            stringInitState = mapper.writeValueAsString(initialState);
        } catch (JsonProcessingException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        model.addAttribute("deployment", environmentVariablesAndProperties.getDeployment());
        model.addAttribute("cssFolder", environmentVariablesAndProperties.getCssFolder());
        model.addAttribute("jsFolder", environmentVariablesAndProperties.getJsFolder());
        model.addAttribute("picFolder", environmentVariablesAndProperties.getServiceImagesFolder());

        model.addAttribute("stringInitState", stringInitState);
        model.addAttribute("initialState", initialState);
        return "doctor";
    }

    @RequestMapping(value = "/clinics/{clinic_id}", method = RequestMethod.GET)
    public String showClinic(Locale locale, Model model,
                             @PathVariable("clinic_id") String clinic_id,
                             @RequestParam(value = "speciality", defaultValue = "all") String speciality_id,
                             @RequestParam(value = "region", defaultValue = "all") String region_id) {
        Clinic clinic = null;

        if (clinic_id.matches("[0-9]+")) {
            clinic = clinService.get(Long.parseLong(clinic_id));
            model.addAttribute("clinic", clinic);
        }
        InitialState initialState = new InitialState();
        if (speciality_id.matches("[0-9]+")) {
            String specName = specService.get(Long.parseLong(speciality_id)).getSpecName();
            model.addAttribute("specName", specName);
            initialState.setSpecName(specName);
        }
        String distName = distService.getByRegion(clinic.getRegions().getRegion_id()).getDistName();
        initialState.setDistName(distName);
        initialState.setDoctors(new Results());
        initialState.setHome(Constants.ALL);
        initialState.setKids(Constants.ALL);
        initialState.setNetwork(Constants.ALL);
        initialState.setRegionId(region_id);
        initialState.setSpecialityId(speciality_id);
        initialState.setSearchType("clinics");
        initialState.setHome(Constants.ALL);
        initialState.setKids(Constants.ALL);
        initialState.setOptionsReg(new ArrayList());
        initialState.setOptionsSpec(new ArrayList());
        initialState.setClinic(clinic);
        List<Doctor> clinicDoctors = docService.getListByClinicAndSpeciality(clinic_id,
                speciality_id);
        model.addAttribute("clinicDoctors", clinicDoctors);
        initialState.setClindocs(clinicDoctors);
        List<Promo> clinicDiscounts = (List<Promo>) discountService.getByClinicAndSpecialityAndRegion(
                clinic_id, Constants.ALL, Constants.ALL, Constants.PAGE_SIZE, 1).getResultList();
        model.addAttribute("clinicDiscounts", clinicDiscounts);

        List<Review> clinicReviews = reviewService.getByClinicIdI(Long.parseLong(clinic_id));
        model.addAttribute("clinicReviews", clinicReviews);
        List<ClinicSimilar> similars = clinicSimilarService.getAlike(clinic);
        model.addAttribute("similars", similars);
        initialState.setSimilars(similars);
        String stringInitState = "";
        try {
            stringInitState = mapper.writeValueAsString(initialState);
        } catch (JsonProcessingException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        model.addAttribute("deployment", environmentVariablesAndProperties.getDeployment());
        model.addAttribute("cssFolder", environmentVariablesAndProperties.getCssFolder());
        model.addAttribute("jsFolder", environmentVariablesAndProperties.getJsFolder());
        model.addAttribute("picFolder", environmentVariablesAndProperties.getServiceImagesFolder());

        model.addAttribute("stringInitState", stringInitState);
        model.addAttribute("initialState", initialState);
        return "clinic";
    }

    @RequestMapping(value = "/clinics/{clinic_id}/reviews", method = RequestMethod.GET)
    public String showClinicReviews(Locale locale, Model model,
                                    @PathVariable("clinic_id") String clinic_id,
                                    @RequestParam(value = "speciality", defaultValue = "all") String speciality_id,
                                    @RequestParam(value = "region", defaultValue = "all") String region_id) {
        Clinic clinic = null;

        if (clinic_id.matches("[0-9]+")) {
            clinic = clinService.get(Long.parseLong(clinic_id));
            model.addAttribute("clinic", clinic);
        }
        InitialState initialState = new InitialState();
        if (speciality_id.matches("[0-9]+")) {
            String specName = specService.get(Long.parseLong(speciality_id)).getSpecName();
            model.addAttribute("specName", specName);
            initialState.setSpecName(specName);
        }
        String distName = distService.getByRegion(clinic.getRegions().getRegion_id()).getDistName();
        initialState.setDistName(distName);
        initialState.setDoctors(new Results());
        initialState.setHome(Constants.ALL);
        initialState.setKids(Constants.ALL);
        initialState.setNetwork(Constants.ALL);
        initialState.setRegionId(region_id);
        initialState.setSpecialityId(speciality_id);
        initialState.setSearchType("doctors");
        initialState.setHome(Constants.ALL);
        initialState.setKids(Constants.ALL);
        initialState.setOptionsReg(new ArrayList());
        initialState.setOptionsSpec(new ArrayList());
        initialState.setClinic(clinic);

        List<ClinicSearchResultShort> similars = clinService.getAlike(clinic);
        model.addAttribute("similars", similars);
        initialState.setSimilars(similars);
        String stringInitState = "";
        try {
            stringInitState = mapper.writeValueAsString(initialState);
        } catch (JsonProcessingException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        model.addAttribute("deployment", environmentVariablesAndProperties.getDeployment());
        model.addAttribute("cssFolder", environmentVariablesAndProperties.getCssFolder());
        model.addAttribute("jsFolder", environmentVariablesAndProperties.getJsFolder());
        model.addAttribute("picFolder", environmentVariablesAndProperties.getServiceImagesFolder());

        model.addAttribute("stringInitState", stringInitState);
        model.addAttribute("initialState", initialState);
        return "clinic-reviews";
    }

    @RequestMapping(value = "/leaveReview", method = RequestMethod.GET)
    public String leaveReview(Locale locale, Model model,
                              @RequestParam(value = "id", defaultValue = "notId") String appointmentId,
                              @RequestParam(value = "t", defaultValue = "-") String token)
            throws NoHandlerFoundException {

        logger.info("User requested page for leave review for appointment appointmentId {}.", appointmentId);

        if (appointmentId.matches("[0-9]+") || !token.matches("[0-9a-zA-Z]+")) {
            Appointment appointment = appointmentService.get(Long.parseLong(appointmentId));
            if (appointment != null && token.equals(appointment.getToken())) {
                DoctorProfileDTO doctorProfile = doctorProfileService
                        .getDoctorProfileDetails(appointment.getDoctorProfileId().toString());
                Clinic clinic = clinService.get(doctorProfile.getClinic_id());


                model.addAttribute("deployment", environmentVariablesAndProperties.getDeployment());
                model.addAttribute("cssFolder", environmentVariablesAndProperties.getCssFolder());
                model.addAttribute("jsFolder", environmentVariablesAndProperties.getJsFolder());
                model.addAttribute("picFolder", environmentVariablesAndProperties.getServiceImagesFolder());

                model.addAttribute("clinic", clinic);
                model.addAttribute("doctorProfile", doctorProfile);
                model.addAttribute("appointmentId", appointment.getId());
                model.addAttribute("t", appointment.getToken());
                model.addAttribute("date", Utils.dateToUTCString(appointment.getStartTime()));
                logger.info("Return page for leave review for appointment appointmentId {}.", appointmentId);
                return "user_rating";
            }
        }
        throw new NoHandlerFoundException(HttpStatus.NOT_FOUND.getReasonPhrase(), "/leaveReview",
                null);
    }

    @RequestMapping(value = "/feedback", method = RequestMethod.GET)
    public String sendFeedback(Locale locale, Model model)
            throws JsonProcessingException {
        return showIndex(locale, model);
    }

}
