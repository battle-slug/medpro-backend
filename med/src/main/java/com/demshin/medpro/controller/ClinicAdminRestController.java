package com.demshin.medpro.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.demshin.medpro.dto.ClinicUserDTO;
import com.demshin.medpro.dto.DoctorProfileDTO;
import com.demshin.medpro.dto.ScheduleVacationsDTO;
import com.demshin.medpro.entities.Appointment;
import com.demshin.medpro.entities.Day;
import com.demshin.medpro.entities.Doctor;
import com.demshin.medpro.entities.DoctorName;
import com.demshin.medpro.entities.Option;
import com.demshin.medpro.entities.Promo;
import com.demshin.medpro.entities.Schedule;
import com.demshin.medpro.entities.Speciality;
import com.demshin.medpro.entities.User;
import com.demshin.medpro.exception.IllegalDataException;
import com.demshin.medpro.service.AppointmentService;
import com.demshin.medpro.service.ClinicService;
import com.demshin.medpro.service.DoctorProfileService;
import com.demshin.medpro.service.DoctorService;
import com.demshin.medpro.service.PatientService;
import com.demshin.medpro.service.DiscountService;
import com.demshin.medpro.service.ReviewService;
import com.demshin.medpro.service.ScheduleService;
import com.demshin.medpro.service.SpecialityService;
import com.demshin.medpro.util.Constants;

/**
 * Handles requests for the application home page.
 */

@Controller
public class ClinicAdminRestController {

    private static final Logger logger = LoggerFactory.getLogger(ClinicAdminRestController.class);

    /**
     * Simply selects the home view to render by returning its name.
     */

    @Autowired
    DoctorService docService;

    @Autowired
    DoctorProfileService doctorProfileService;

    @Autowired
    SpecialityService specService;

    @Autowired
    ScheduleService scheduleService;

    @Autowired
    ClinicService clinicService;

    @Autowired
    AppointmentService appointmentService;

    @Autowired
    PatientService patientService;

    @Autowired
    ReviewService reviewService;

    @Autowired
    DiscountService discountService;

	/*
     * returns ordered list of clinic doctors filtered with parameters
	 */

    @ResponseBody
    @RequestMapping(value = "/api/clinic_administration/doctors", method = RequestMethod.GET, produces = {
            "application/json"})
    public ResponseEntity getMyDoctors(HttpServletRequest request, HttpServletResponse response,
                                       @RequestParam(value = "speciality_id", defaultValue = "all") String speciality_id,
                                       @RequestParam(value = "state", defaultValue = "all") String state,
                                       @RequestParam(value = "kids", defaultValue = "all") String kids,
                                       @RequestParam(value = "home", defaultValue = "all") String home,
                                       @RequestParam(value = "page", defaultValue = "1") int page,
                                       @RequestParam(value = "doctorprofile_id", defaultValue = "all") String doctorprofile_id,
                                       @RequestParam(value = "orderBy", defaultValue = "lastname") String orderBy) {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            String username = ((UserDetails) principal).getUsername();
            logger.info("List of doctors requested by clinic admin panel with logged in user {}",
                    username);
            Map<String, Object> doctors = docService.getListForClinic(
                    ((User) principal).getClinic_id().toString(), speciality_id, kids, home,
                    Constants.PAGE_SIZE, page, state, orderBy, doctorprofile_id);
            Map<String, Object> queryParams = new HashMap<>();
            queryParams.put("speciality_id", speciality_id);
            queryParams.put("state", state);
            queryParams.put("kids", kids);
            queryParams.put("home", home);
            queryParams.put("doctorprofile_id", doctorprofile_id);
            queryParams.put("orderBy", orderBy);
            doctors.put("queryParams", queryParams);
            logger.info("Returning doctors list requested by logged in user {}", username);
            return new ResponseEntity<>(doctors, HttpStatus.OK);
        } else {
            logger.info("Principal is anonimous, not autorized");
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }
    }

    @ResponseBody
    @RequestMapping(value = "/api/clinic_administration/appointments", method = RequestMethod.GET, produces = {
            "application/json"})
    public ResponseEntity getAppointments(HttpServletRequest request,
                                            HttpServletResponse response,
                                            @RequestParam(value = "doctorprofileId", defaultValue = "-1") String doctorprofileId,
                                            @RequestParam(value = "name", defaultValue = "") String name,
                                            @RequestParam(value = "specialityId", defaultValue = "-1") String specialityId,
                                            @RequestParam(value = "phone", defaultValue = "all") String phone,
                                            @RequestParam(value = "page", defaultValue = "1") int page,
                                            @RequestParam(value = "appointmentState", defaultValue = "all") String state,
                                            @RequestParam(value = "orderBy", defaultValue = "doctorname") String orderBy,
                                            @RequestParam(value = "beginning", defaultValue = "all") String beginning,
                                            @RequestParam(value = "end", defaultValue = "all") String end) {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            String username = ((UserDetails) principal).getUsername();
            logger.info("List of appointments requested by clinic admin panel with logged in user "
                    + "{}", username);
            Map<String, Object> appointments = appointmentService.getByFilter(
                    ((User) principal).getClinic_id(), Long.parseLong(doctorprofileId), name,
                    Long.parseLong(specialityId), phone, state, orderBy, page, beginning, end);
            Map<String, Object> queryParams = new HashMap<>();
            queryParams.put("doctorprofileId", doctorprofileId);
            queryParams.put("name", name);
            queryParams.put("specialityId", specialityId);
            queryParams.put("phone", phone);
            queryParams.put("appointmentState", state);
            queryParams.put("orderBy", orderBy);
            queryParams.put("beginning", beginning);
            queryParams.put("end", end);
            appointments.put("queryParams", queryParams);
            logger.info("Returning appointmetns list requested by logged in user {}", username);
            return new ResponseEntity<>(appointments, HttpStatus.OK);
        } else {
            logger.info("Principal is anonimous, not autorized");
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }
    }

    /**
     * Returns list of reviews for current clinic using specified parameters.
     */

    @ResponseBody
    @RequestMapping(value = "/api/clinic_administration/reviews", method = RequestMethod.GET, produces = {
            "application/json"})
    public ResponseEntity getReviews(HttpServletRequest request,
                                     HttpServletResponse response,
                                     @RequestParam(value = "doctorprofileId", defaultValue = "-1") String doctorprofileId,
                                     @RequestParam(value = "specialityId", defaultValue = "-1") String specialityId,
                                     @RequestParam(value = "page", defaultValue = "1") int page,
                                     @RequestParam(value = "orderBy", defaultValue = "date") String orderBy,
                                     @RequestParam(value = "beginning", defaultValue = "all") String beginning,
                                     @RequestParam(value = "end", defaultValue = "all") String end) {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            String username = ((UserDetails) principal).getUsername();
            Long clinicId = ((User) principal).getClinic_id();
            logger.info("List of reviews requested by clinic {} admin panel with logged in user "
                    + "{}", clinicId, username);
            Map<String, Object> reviews = reviewService.getByFilter(
                    clinicId, Long.parseLong(doctorprofileId),
                    Long.parseLong(specialityId), orderBy, page, beginning, end);
            Map<String, Object> queryParams = new HashMap<>();
            queryParams.put("doctorprofileId", doctorprofileId);
            queryParams.put("specialityId", specialityId);
            queryParams.put("orderBy", orderBy);
            queryParams.put("beginning", beginning);
            queryParams.put("end", end);
            reviews.put("queryParams", queryParams);
            logger.info("Returning reviews list for clinic {} requested by logged in user {}", clinicId, username);
            return new ResponseEntity<>(reviews, HttpStatus.OK);
        } else {
            logger.info("Principal is anonimous, not autorized");
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }
    }

    @ResponseBody
    @RequestMapping(value = "/api/clinic_administration/discounts", method = RequestMethod.GET, produces = {
            "application/json"})
    public ResponseEntity getDiscounts(HttpServletRequest request, HttpServletResponse response,
                                       @RequestParam(value = "specialityId", defaultValue = "-1") String specialityId,
                                       @RequestParam(value = "discountState", defaultValue = "all") String state,
                                       @RequestParam(value = "page", defaultValue = "1") int page,
                                       @RequestParam(value = "orderBy", defaultValue = "validTo") String orderBy,
                                       @RequestParam(value = "beginning", defaultValue = "all") String beginning,
                                       @RequestParam(value = "end", defaultValue = "all") String end) {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            String username = ((UserDetails) principal).getUsername();
            logger.info(
                    "List of discounts requested by clinic admin panel with logged in user " + "{}",
                    username);
            Map<String, Object> reviews = discountService.getByFilter(
                    ((User) principal).getClinic_id(), Long.parseLong(specialityId),
                    beginning, end, state, orderBy, page);
            Map<String, Object> queryParams = new HashMap<>();
            queryParams.put("specialityId", specialityId);
            queryParams.put("orderBy", orderBy);
            queryParams.put("beginning", beginning);
            queryParams.put("end", end);
            queryParams.put("state", end);
            reviews.put("queryParams", queryParams);
            logger.info("Returning discounts list requested by logged in user {}", username);
            return new ResponseEntity<>(reviews, HttpStatus.OK);
        } else {
            logger.info("Principal is anonimous, not autorized");
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }
    }

    @ResponseBody
    @RequestMapping(value = "/api/clinic_administration/createDiscount", method = RequestMethod.POST, consumes = {
            "application/json"}, produces = {"application/json"})
    public ResponseEntity createDiscount(HttpServletRequest request, HttpServletResponse response,
                                         @RequestBody Promo promo) {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            String username = ((UserDetails) principal).getUsername();
            logger.info("Discount saving requested by logged in user {}", username);
            Long clinic_id = ((User) principal).getClinic_id();
            Promo createdPromo = null;
            try {
                createdPromo = discountService.create(promo, clinic_id);
            } catch (IllegalDataException e) {
                logger.info("Unable to save Discount by logged in user {}", username);
                return new ResponseEntity<>(e.getCauses(), HttpStatus.UNPROCESSABLE_ENTITY);
            }
            logger.info("Successfully created new discount by logged in user {}", username);
            return new ResponseEntity<>(createdPromo, HttpStatus.OK);
        } else {
            logger.warn("Principal is anonimous, not autorized");
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }
    }

    @ResponseBody
    @RequestMapping(value = "/api/clinic_administration/saveDiscount", method = RequestMethod.POST, consumes = {
            "application/json"}, produces = {"application/json"})
    public ResponseEntity saveDiscount(HttpServletRequest request, HttpServletResponse response,
                                       @RequestBody Promo promo) {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            String username = ((UserDetails) principal).getUsername();
            logger.info("Discount saving requested by logged in user {}", username);
            Long clinic_id = ((User) principal).getClinic_id();
            Promo savedPromo = null;
            try {
                savedPromo = discountService.save(promo, clinic_id);
            } catch (IllegalDataException e) {
                logger.info("Unable to save Discount by logged in user {}", username);
                return new ResponseEntity<>(e.getCauses(), HttpStatus.UNPROCESSABLE_ENTITY);
            }
            logger.info("Successfully saved discount by logged in user {}", username);
            return new ResponseEntity<>(savedPromo, HttpStatus.OK);
        } else {
            logger.warn("Principal is anonimous, not autorized");
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }
    }

    @ResponseBody
    @RequestMapping(value = "/api/clinic_administration/deleteDiscount", method = RequestMethod.DELETE, produces = {
            "application/json"})
    public ResponseEntity deleteDiscount(HttpServletRequest request, HttpServletResponse response,
                                         @RequestParam(value = "id", defaultValue = "-1") String promoId) {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            String username = ((UserDetails) principal).getUsername();
            logger.info("Promo with id {} deleting requested by logged in user {}", promoId,
                    username);
            if (promoId.equals(-1)) {
                logger.info("Promo id {} requested by logged in user {} is wrong, returning",
                        promoId, username);
                return new ResponseEntity<>("This profile doesn't exist",
                        HttpStatus.UNPROCESSABLE_ENTITY);
            } else {
                Long clinic_id = ((User) principal).getClinic_id();

                try {
                    Long promoIdParsed = Long.parseLong(promoId);
                    discountService.delete(promoIdParsed, clinic_id);
                } catch (IllegalDataException e) {
                    logger.info("Unable to delete Discount by logged in user {}", username);
                    return new ResponseEntity<>(e.getCauses(), HttpStatus.UNPROCESSABLE_ENTITY);
                }
                return new ResponseEntity<>(Arrays.asList("Deleted successfully"), HttpStatus.OK);
            }
        } else {
            logger.warn("Principal is anonimous, not autorized");
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }
    }

    @ResponseBody
    @RequestMapping(value = "/api/clinic_administration/getDiscount", method = RequestMethod.GET, produces = {
            "application/json"})
    public ResponseEntity getDiscount(HttpServletRequest request, HttpServletResponse response,
                                      @RequestParam(value = "id", defaultValue = "-1") String id) {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            String username = ((UserDetails) principal).getUsername();
            logger.info("Discount {} requested by logged in user {}", id, username);
        } else {
            logger.warn("Discount {} requested by anonimous user.");
        }
        Long clinic_id = ((User) principal).getClinic_id();
        Promo promo = discountService.get(Long.parseLong(id));
        logger.info("Returning discount with id {}", id);
        return new ResponseEntity<>(promo, HttpStatus.OK);
    }

    /*
     * returns list of doctor specialities to show in the doctor edit form
     */
    @ResponseBody
    @RequestMapping(value = "/api/getDoctorSpecialitiesList", method = RequestMethod.GET, produces = {
            "application/json"})
    public ResponseEntity getDoctorSpecialitiesList(HttpServletRequest request,
                                                    HttpServletResponse response,
                                                    @RequestParam(value = "doctorProfile_id", defaultValue = "-1") String doctorProfile_id) {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            String username = ((UserDetails) principal).getUsername();
            logger.info(
                    "List of doctor specialities for doctorProfile_id {} requested by clinic admin panel with logged in user {}",
                    doctorProfile_id, username);
            Set<Speciality> specialities = specService
                    .getByDoctorAndClinic(Long.parseLong(doctorProfile_id));
            logger.info(
                    "Returning doctors specialities list of size {} requested by logged in user {}",
                    specialities.size(), username);
            return new ResponseEntity<>(specialities, HttpStatus.OK);
        } else {
            logger.warn("Principal is anonimous, not autorized");
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

    }

    /*
     * returns list of doctor names filtered with substring in the doctor's name
     * combined as the firstname+' '+lastname used for the creation of new
     * doctor profile for existing doctor
     */
    @ResponseBody
    @RequestMapping(value = "/api/findDoctorByName", method = RequestMethod.GET, produces = {
            "application/json"})
    public ResponseEntity findDoctorBaseByName(HttpServletRequest request,
                                               HttpServletResponse response,
                                               @RequestParam(value = "input", defaultValue = "") String input) {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            String username = ((UserDetails) principal).getUsername();
            logger.info("Doctor names for input {} requested by logged in user {}", input,
                    username);
            List<DoctorName> names = new ArrayList<DoctorName>();
            if (input.trim().length() > 0) {
                names = docService.getNamesByInput(input);
            }
            logger.info("Returning Doctor names list of size {} requested by logged in user {}",
                    names.size(), username);
            return new ResponseEntity<>(names, HttpStatus.OK);
        } else {
            logger.warn("Principal is anonimous, not autorized");
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }
    }

    /*
     * Returns list of Patient names filtered with substring in the patients's
     * name.
     */
    @ResponseBody
    @RequestMapping(value = "/api/findPatientByName", method = RequestMethod.GET, produces = {
            "application/json"})
    public ResponseEntity findPatientByName(HttpServletRequest request,
                                            HttpServletResponse response,
                                            @RequestParam(value = "input", defaultValue = "") String input) {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            String username = ((UserDetails) principal).getUsername();
            logger.info("Patient names for input {} requested by logged in user {}", input,
                    username);
            List<Option> names = new ArrayList<Option>();
            if (input.trim().length() > 0) {
                names = patientService.getPatientNames(input);
            }
            logger.info(
                    "Returning patient names list of size {} for input {} requested by logged in user {}",
                    names.size(), input, username);
            return new ResponseEntity<>(names, HttpStatus.OK);
        } else {
            logger.warn("Principal is anonimous, not autorized");
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }
    }

    @ResponseBody
    @RequestMapping(value = "/api/doctorOptions", method = RequestMethod.GET, produces = {
            "application/json"})
    public ResponseEntity getDoctorOptions(HttpServletRequest request,
                                           HttpServletResponse response) {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            User user = (User) principal;
            String username = user.getUsername();
            logger.info("Doctor names options requested by logged in user {}", username);
            List<Option> names = new ArrayList<Option>();

            names = doctorProfileService.getAllNamesForClinic(user.getClinic().getClinic_id());

            logger.info(
                    "Returning Doctor names options list of size {} requested by logged in user {}",
                    names.size(), username);
            return new ResponseEntity<>(names, HttpStatus.OK);
        } else {
            logger.warn("Principal is anonimous, not autorized");
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }
    }

    /*
     * Returns list of Patient names filtered with substring in the patients's
     * name.
     */
    @ResponseBody
    @RequestMapping(value = "/api/findPatientPhone", method = RequestMethod.GET, produces = {
            "application/json"})
    public ResponseEntity findPatientPhone(HttpServletRequest request, HttpServletResponse response,
                                           @RequestParam(value = "input", defaultValue = "") String input) {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            String username = ((UserDetails) principal).getUsername();
            logger.info("Patient phones for input {} requested by logged in user {}", input,
                    username);
            List<Option> phones = new ArrayList<Option>();
            if (input.trim().length() > 0) {
                phones = patientService.getPatientPhones(input);
            }
            logger.info(
                    "Returning patient phones list of size {} for input {} requested by logged in user {}",
                    phones.size(), input, username);
            return new ResponseEntity<>(phones, HttpStatus.OK);
        } else {
            logger.warn("Principal is anonimous, not autorized");
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }
    }

    @ResponseBody
    @RequestMapping(value = "/api/getIntervalsByDoctorId", method = RequestMethod.GET, produces = {
            "application/json"})
    public ResponseEntity getIntervalsByDoctorId(HttpServletRequest request,
                                                 HttpServletResponse response,
                                                 @RequestParam(value = "doctor_id", defaultValue = "") String doctor_id) {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            String username = ((UserDetails) principal).getUsername();
            logger.info("Doctor intervals for doctor with id {} requested by logged in user {}",
                    doctor_id, username);
            List<Day> days = scheduleService.getAllDoctorIntervals(doctor_id);
            logger.info(
                    "Returning Doctor intervals for doctor with id {} requested by logged in user {}",
                    doctor_id, username);
            return new ResponseEntity<>(days, HttpStatus.OK);
        } else {
            logger.warn("Principal is anonimous, not autorized");
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }
    }

    @ResponseBody
    @RequestMapping(value = "/api/saveDoctor", method = RequestMethod.POST, consumes = {
            "application/json"}, produces = {"application/json"})
    public ResponseEntity saveDoctor(HttpServletRequest request, HttpServletResponse response,
                                     @RequestBody DoctorProfileDTO doctorProfileSaveDTO) {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            String username = ((UserDetails) principal).getUsername();
            logger.info("Doctor saving requested by logged in user {}", username);
            Long clinic_id = ((User) principal).getClinic_id();
            try {
                doctorProfileService.saveWithSchedule(doctorProfileSaveDTO, clinic_id.toString());
            } catch (IllegalDataException e) {
                logger.info("Unable to save Doctor by logged in user {}", username);
                return new ResponseEntity<>(e.getCauses(), HttpStatus.INTERNAL_SERVER_ERROR);
            }
            logger.info("Successfully saved doctor by logged in user {}", username);
            return new ResponseEntity<>(Arrays.asList("Saved successfully"), HttpStatus.OK);
        } else {
            logger.warn("Principal is anonimous, not autorized");
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }
    }

    @ResponseBody
    @RequestMapping(value = "/api/createDoctor", method = RequestMethod.POST, consumes = {
            "application/json"}, produces = {"application/json"})
    public ResponseEntity createDoctor(HttpServletRequest request, HttpServletResponse response,
                                       @RequestBody DoctorProfileDTO doctorProfileDTO) {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            String username = ((UserDetails) principal).getUsername();
            logger.info("Doctor saving requested by logged in user {}", username);
            Long clinic_id = ((User) principal).getClinic_id();
            Doctor resultDoctor = new Doctor();
            try {
                resultDoctor = doctorProfileService.createWithSchedule(doctorProfileDTO,
                        clinic_id.toString());
            } catch (IllegalDataException e) {
                logger.info("Unable to save Doctor by logged in user {}", username);
                return new ResponseEntity<>(e.getCauses(), HttpStatus.INTERNAL_SERVER_ERROR);
            }
            logger.info("Successfully saved doctor by logged in user {}", username);
            return new ResponseEntity<>(resultDoctor, HttpStatus.OK);
        } else {
            logger.warn("Principal is anonimous, not autorized");
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }
    }

    @ResponseBody
    @RequestMapping(value = "/api/getProspectSchedule", method = RequestMethod.POST, consumes = {
            "application/json"}, produces = {"application/json"})
    public ResponseEntity getProspectSchedule(HttpServletRequest request,
                                              HttpServletResponse response, @RequestBody ScheduleVacationsDTO scheduleVacationsDTO,
                                              @RequestParam(value = "month", defaultValue = "") String month,
                                              @RequestParam(value = "year", defaultValue = "") String year) {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            logger.info("New prospect schedule requested for month {} year {}", month, year);
            List<Day> monthSchedule = new ArrayList<Day>();
            // try {
            if (month.matches("[0-9]+") && year.matches("[0-9]+")) {
                Integer monthNumber = Integer.parseInt(month);
                // We need this because momentjs in the frontend uses 0-11 as
                // month
                // numbers.
                monthNumber++;
                Integer yearNumber = Integer.parseInt(year);
                monthSchedule = scheduleService.getMonthSchedule(scheduleVacationsDTO, monthNumber,
                        yearNumber);
                logger.info("Successfully computed schedule for month {} year {}", month, year);
                return new ResponseEntity<>(monthSchedule, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(monthSchedule, HttpStatus.UNPROCESSABLE_ENTITY);
            }
        } else {
            logger.warn("Principal is anonimous, not autorized");
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }
    }

    @ResponseBody
    @RequestMapping(value = "/api/getSchedule", method = RequestMethod.GET, consumes = {
            "application/json"}, produces = {"application/json"})
    public ResponseEntity getDoctorProfileSchedule(HttpServletRequest request,
                                                   HttpServletResponse response,
                                                   @RequestParam(value = "doctorProfileId", defaultValue = "-1") String doctorProfileId,
                                                   @RequestParam(value = "month", defaultValue = "") String month,
                                                   @RequestParam(value = "year", defaultValue = "") String year) {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            logger.info("Schedule requested for month {} year {} doctorProfileId {}", month, year,
                    doctorProfileId);
            List<Day> monthSchedule = new ArrayList<Day>();
            // try {
            if (month.matches("[0-9]+") && year.matches("[0-9]+")
                    && doctorProfileId.matches("[0-9]+")) {
                Integer monthNumber = Integer.parseInt(month);

                Integer yearNumber = Integer.parseInt(year);
                // We need this because momentjs in the frontend uses 0-11 as
                // month
                // numbers.
                monthNumber++;
                Long doctorProfileIdParsed = Long.parseLong(doctorProfileId);
                monthSchedule = scheduleService.getMonthSchedule(doctorProfileId, monthNumber,
                        yearNumber, null);
                logger.info(
                        "Successfully computed schedule for month {} year {} doctorProfileId {}",
                        month, year, doctorProfileId);
                return new ResponseEntity<>(monthSchedule, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(monthSchedule, HttpStatus.UNPROCESSABLE_ENTITY);
            }
        } else {
            logger.warn("Principal is anonimous, not autorized");
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }
    }

    @ResponseBody
    @RequestMapping(value = "/api/cancelAppointment", method = RequestMethod.DELETE, produces = {
            "application/json"})
    public ResponseEntity cancelAppointment(HttpServletRequest request,
                                            HttpServletResponse response,
                                            @RequestParam(value = "id", defaultValue = "-1") String appointmentId) {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            String username = ((UserDetails) principal).getUsername();
            logger.info("Appointment with id {} cancellation requested by logged in user {}",
                    appointmentId, username);
            if (appointmentId.equals(-1)) {
                logger.info("Appointment id {} requested by logged in user {} is wrong, returning",
                        appointmentId, username);
                return new ResponseEntity<>("This appointment doesn't exist",
                        HttpStatus.UNPROCESSABLE_ENTITY);
            } else {
                Long clinicId = ((User) principal).getClinic_id();
                appointmentService.cancel(Long.parseLong(appointmentId), clinicId, username);
                return new ResponseEntity<>("Deleted", HttpStatus.OK);
            }
        } else {
            logger.warn("Principal is anonimous, not autorized");
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }
    }

    @ResponseBody
    @RequestMapping(value = "/api/clinic_administration/reportReview", method = RequestMethod.POST, produces = {
            "application/json"})
    public ResponseEntity reportReview(HttpServletRequest request,
                                       HttpServletResponse response,
                                       @RequestParam(value = "id", defaultValue = "-1") String appointmentId) {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            String username = ((UserDetails) principal).getUsername();
            logger.info(
                    "Review for appointment with id {} report to moderator requested by logged in user {}",
                    appointmentId, username);
            if (appointmentId.equals(-1)) {
                logger.info(
                        "Review for appointment with id {} report to moderator requested by logged in user {} "
                                + "is wrong, returning",
                        appointmentId, username);
                return new ResponseEntity<>("This appointment doesn't exist",
                        HttpStatus.UNPROCESSABLE_ENTITY);
            } else {
                long clinicId = ((User) principal).getClinic_id();
                Long appointmentIdParsed = Long.parseLong(appointmentId);
                try {
                    long appointmentClinicId = appointmentService
                            .getClinicIdForAppointment(appointmentIdParsed);
                    if (clinicId != appointmentClinicId) {
                        logger.info(
                                "Appointment with id {} cannot be changed by the clinic id {} and user {} "
                                        + "because it's the appontment of another clinic",
                                appointmentId, clinicId, username);
                        return new ResponseEntity<>("Wrong id", HttpStatus.UNPROCESSABLE_ENTITY);
                    }
                    reviewService.report(appointmentIdParsed);
                } catch (NumberFormatException e) {
                    return new ResponseEntity<>("Wrong id", HttpStatus.UNPROCESSABLE_ENTITY);
                } catch (IllegalDataException e) {
                    return new ResponseEntity<>(e.getCauses(), HttpStatus.UNPROCESSABLE_ENTITY);
                }
                return new ResponseEntity<>("Reported.", HttpStatus.OK);
            }
        } else {
            logger.warn("Principal is anonimous, not autorized");
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }
    }

    @ResponseBody
    @RequestMapping(value = "/api/deleteDoctor", method = RequestMethod.DELETE, produces = {
            "application/json"})
    public ResponseEntity deleteDoctor(HttpServletRequest request, HttpServletResponse response,
                                       @RequestParam(value = "doctorProfile_id", defaultValue = "-1") String doctorProfile_id) {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            String username = ((UserDetails) principal).getUsername();
            logger.info("Doctor Profile with id {} deleting requested by logged in user {}",
                    doctorProfile_id, username);
            if (doctorProfile_id.equals(-1)) {
                logger.info(
                        "Doctor Profile id {} requested by logged in user {} is wrong, returning",
                        doctorProfile_id, username);
                return new ResponseEntity<>("This profile doesn't exist",
                        HttpStatus.UNPROCESSABLE_ENTITY);
            } else {
                Long clinic_id = ((User) principal).getClinic_id();
                doctorProfileService.delete(doctorProfile_id, clinic_id.toString());
                return new ResponseEntity<>(Arrays.asList("Deleted successfully"), HttpStatus.OK);
            }
        } else {
            logger.warn("Principal is anonimous, not autorized");
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }
    }

    @ResponseBody
    @RequestMapping(value = "/api/getProfileSchedule", method = RequestMethod.GET, produces = {
            "application/json"})
    public ResponseEntity getProfileSchedule(HttpServletRequest request,
                                             HttpServletResponse response,
                                             @RequestParam(value = "doctorProfileId", defaultValue = "-1") String doctorProfileId) {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            String username = ((UserDetails) principal).getUsername();
            logger.info("Doctor schedule for doctor with id {} requested by logged in user {}",
                    doctorProfileId, username);
            if (doctorProfileId.equals(-1)) {
                logger.info("Doctor id {} requested by logged in user {} is wrong, returning",
                        doctorProfileId, username);
                return new ResponseEntity<>(HttpStatus.UNPROCESSABLE_ENTITY);
            }

            List<Schedule> schedules = scheduleService.getAllByDoctorProfileId(doctorProfileId);
            logger.info(
                    "Returning Doctor schedule for doctor with id {} requested by logged in user {}",
                    doctorProfileId, username);
            return new ResponseEntity<>(schedules.size() == 0 ? "" : schedules.get(0),
                    HttpStatus.OK);
        } else {
            logger.warn("Principal is anonimous, not autorized");
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }
    }

    @ResponseBody
    @RequestMapping(value = "/api/getAppointmentDetails", method = RequestMethod.GET, produces = {
            "application/json"})
    public ResponseEntity getAppointmentDetails(HttpServletRequest request,
                                                HttpServletResponse response,
                                                @RequestParam(value = "id", defaultValue = "-1") Long id) {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            String username = ((UserDetails) principal).getUsername();
            logger.info(
                    "Appointment details for Appointment with id {} requested by logged in user {}",
                    id, username);
            if (id.equals(-1)) {
                logger.info(
                        "Appointment id details {} requested by logged in user {} is wrong, returning",
                        id, username);
                return new ResponseEntity<>(HttpStatus.UNPROCESSABLE_ENTITY);
            }
            Appointment appointment = null;
            Long clinicId = ((User) principal).getClinic_id();
            try {
                appointment = appointmentService.get(id, clinicId, false);
            } catch (IllegalDataException e) {
                return new ResponseEntity<>(e.getCauses(), HttpStatus.UNPROCESSABLE_ENTITY);
            }
            logger.info(
                    "Returning Appointment details for Appointment with id {} requested by logged in user {}",
                    id, username);
            return new ResponseEntity<>(appointment, HttpStatus.OK);
        } else {
            logger.warn("Principal is anonimous, not autorized");
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }
    }

    @ResponseBody
    @RequestMapping(value = "/api/getDoctorProfileDetails", method = RequestMethod.GET, produces = {
            "application/json"})
    public ResponseEntity getDoctorProfileDetails(HttpServletRequest request,
                                                  HttpServletResponse response,
                                                  @RequestParam(value = "doctorProfile_id", defaultValue = "-1") String doctorProfile_id) {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            String username = ((UserDetails) principal).getUsername();
            logger.info("Doctor details for doctor with id {} requested by logged in user {}",
                    doctorProfile_id, username);
            if (doctorProfile_id.equals(-1)) {
                logger.info(
                        "Doctor profile id details {} requested by logged in user {} is wrong, returning",
                        doctorProfile_id, username);
                return new ResponseEntity<>(HttpStatus.UNPROCESSABLE_ENTITY);
            }
            DoctorProfileDTO doctorDetails = doctorProfileService
                    .getDoctorProfileDetails(doctorProfile_id);
            logger.info(
                    "Returning Doctor details for doctor profile with id {} requested by logged in user {}",
                    doctorProfile_id, username);
            return new ResponseEntity<>(doctorDetails, HttpStatus.OK);
        } else {
            logger.warn("Principal is anonimous, not autorized");
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }
    }

    @ResponseBody
    @RequestMapping(value = "/api/getMyInfo", method = RequestMethod.GET, produces = {
            "application/json"})
    public ResponseEntity getMyInfo(HttpServletRequest request, HttpServletResponse response) {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            String username = ((UserDetails) principal).getUsername();
            Long clinic_id = ((User) principal).getClinic_id();
            logger.info("Clinic id {} info details by logged in user {}", clinic_id, username);
            ClinicUserDTO clinic = clinicService.getClinicUser(clinic_id);
            logger.info("Returning clinic id {} info details by logged in user {}", clinic_id,
                    username);
            return new ResponseEntity<>(clinic, HttpStatus.OK);
        } else {
            logger.warn("Principal is anonimous, not autorized");
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }
    }

    @ResponseBody
    @RequestMapping(value = "/api/saveMyInfo", method = RequestMethod.POST, consumes = {
            "application/json"}, produces = {"application/json"})
    public ResponseEntity saveClinicUser(HttpServletRequest request, HttpServletResponse response,
                                         @RequestBody ClinicUserDTO clinicUserDTO) {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            UserDetails userDetails = (UserDetails) principal;

            String username = userDetails.getUsername();
            logger.info("Clinic saving requested by logged in user {}", username);
            boolean isClinic = false;
            Collection<? extends GrantedAuthority> authorities = userDetails.getAuthorities();
            for (GrantedAuthority grantedAuthority : authorities) {
                if (grantedAuthority.getAuthority().equals("ROLE_CLINIC")) {
                    isClinic = true;
                    break;
                }
            }
            if (isClinic && ((User) userDetails).getClinic_id()
                    .equals(clinicUserDTO.getClinic().getClinic_id())) {
                try {
                    clinicService.saveClinicUser(clinicUserDTO, userDetails, false);
                } catch (IllegalDataException e) {
                    logger.info("Unable to save Clinic by logged in user {}", username);
                    return new ResponseEntity<>(e.getCauses(), HttpStatus.UNPROCESSABLE_ENTITY);
                }
                logger.info("Successfully saved Clinic by logged in user {}", username);
                return new ResponseEntity<>(Arrays.asList("Saved successfully"), HttpStatus.OK);
            } else {
                logger.info("User {} is not authorized to alter this clinic", username);
                return new ResponseEntity<>(HttpStatus.FORBIDDEN);
            }
        } else {
            logger.warn("Principal is anonimous, not autorized");
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }
    }

    @ResponseBody
    @RequestMapping(value = "/api/markAppointmentOccured", method = RequestMethod.POST, consumes = {
            "application/json"}, produces = {"application/json"})
    public ResponseEntity markAppointmentOccured(HttpServletRequest request,
                                                 HttpServletResponse response,
                                                 @RequestParam(value = "id", defaultValue = "-1") Long id) {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            UserDetails userDetails = (UserDetails) principal;

            String username = userDetails.getUsername();
            logger.info("Clinic saving requested by logged in user {}", username);
            boolean isClinic = false;
            Collection<? extends GrantedAuthority> authorities = userDetails.getAuthorities();
            for (GrantedAuthority grantedAuthority : authorities) {
                if (grantedAuthority.getAuthority().equals("ROLE_CLINIC")) {
                    isClinic = true;
                    break;
                }
            }
            try {
                appointmentService
                        .markAsVisitedAndSendReviewRequest(((User) userDetails).getClinic_id(), id);
            } catch (IllegalDataException e) {
                logger.info(
                        "Unable to mark appointment {} as visited by the patient by logged in user {}",
                        id, username);
                return new ResponseEntity<>(e.getCauses(), HttpStatus.UNPROCESSABLE_ENTITY);
            }
            logger.info(
                    "Successfully marked appointment {} as visited by the patient by logged in user {}",
                    id, username);
            return new ResponseEntity<>(Arrays.asList("Saved successfully"), HttpStatus.OK);

        } else {
            logger.warn("Principal is anonimous, not autorized");
        }
        return new ResponseEntity<>(HttpStatus.FORBIDDEN);
    }

}
