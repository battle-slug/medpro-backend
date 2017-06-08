package com.demshin.medpro.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import javax.mail.MessagingException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.demshin.medpro.dto.ClinicShortDTO;
import com.demshin.medpro.dto.ClinicUserDTO;
import com.demshin.medpro.dto.DoctorSchedule;
import com.demshin.medpro.dto.EmailMessage;
import com.demshin.medpro.dto.Results;
import com.demshin.medpro.dto.ReviewDTO;
import com.demshin.medpro.entities.AccountType;
import com.demshin.medpro.entities.Appointment;
import com.demshin.medpro.entities.ClinicSimilar;
import com.demshin.medpro.entities.Counters;
import com.demshin.medpro.entities.Day;
import com.demshin.medpro.entities.District;
import com.demshin.medpro.entities.Doctor;
import com.demshin.medpro.entities.DoctorSimilar;
import com.demshin.medpro.entities.InsuranceCompany;
import com.demshin.medpro.entities.Speciality;
import com.demshin.medpro.entities.User;
import com.demshin.medpro.exception.IllegalDataException;
import com.demshin.medpro.mail.EmailService;
import com.demshin.medpro.service.AccountTypeService;
import com.demshin.medpro.service.AppointmentService;
import com.demshin.medpro.service.ClinicService;
import com.demshin.medpro.service.ClinicSimilarService;
import com.demshin.medpro.service.CountersService;
import com.demshin.medpro.service.DiscountService;
import com.demshin.medpro.service.DistrictService;
import com.demshin.medpro.service.DoctorPriceService;
import com.demshin.medpro.service.DoctorService;
import com.demshin.medpro.service.DoctorSimilarService;
import com.demshin.medpro.service.InsuranceCompanyService;
import com.demshin.medpro.service.ReviewService;
import com.demshin.medpro.service.ScheduleService;
import com.demshin.medpro.service.SpecialityService;
import com.demshin.medpro.util.Constants;

/**
 * Handles requests for the application home page.
 */

@Controller
public class RestController {

	private static final Logger logger = LoggerFactory.getLogger(RestController.class);

	/**
	 * Simply selects the home view to render by returning its name.
	 */

	@Autowired
	SpecialityService specialityService;

	@Autowired
	ScheduleService scheduleService;

	@Autowired
	DistrictService districtService;

	@Autowired
	DoctorService doctorService;

	@Autowired
	ClinicService clinicService;

	@Autowired
	ClinicSimilarService clinicSimilarService;

	@Autowired
	CountersService countersService;

	@Autowired
	DoctorSimilarService doctorShortService;

	@Autowired
	DoctorPriceService doctorPriceService;

	@Autowired
	DiscountService discountService;

	@Autowired
	AppointmentService appointmentService;

	@Autowired
	InsuranceCompanyService insuranceCompanyService;

	@Autowired
	AccountTypeService accountTypeService;

	@Autowired
	ReviewService reviewService;

	@Autowired
	EmailService emailService;

	@ResponseBody
	@RequestMapping(value = "/api/search/doctors", method = RequestMethod.GET, produces = {
	        "application/json" })
	public Results showDoctorsBySpecialityAndRegion(HttpServletRequest request,
	        HttpServletResponse response,
	        @RequestParam(value = "speciality", defaultValue = "all") String speciality_id,
	        @RequestParam(value = "region", defaultValue = "all") String region_id,
	        @RequestParam(value = "kids", defaultValue = "all") String kids,
	        @RequestParam(value = "home", defaultValue = "all") String home,
	        @RequestParam(value = "page", defaultValue = "1") int page,
	        @RequestParam(value = "orderBy", defaultValue = "rating") String orderBy) {
		return doctorService.getDoctorsByFilter(speciality_id, region_id, kids, home,
		        Constants.PAGE_SIZE, page, orderBy);
	}

	@ResponseBody
	@RequestMapping(value = "/api/search/clinics", method = RequestMethod.GET, produces = {
	        "application/json" })
	public Results showClinicsBySpecialityAndRegion(HttpServletRequest request,
	        HttpServletResponse response,
	        @RequestParam(value = "speciality", defaultValue = "all") String speciality_id,
	        @RequestParam(value = "region", defaultValue = "all") String region_id,
	        @RequestParam(value = "network", defaultValue = "all", required = false) String network,
	        @RequestParam(value = "page", defaultValue = "1", required = false) int page,
	        @RequestParam(value = "orderBy", defaultValue = "rating", required = false) String orderBy) {
		return clinicService.getClinicsByFilter(speciality_id, region_id, network, page, orderBy);
	}

	@ResponseBody
	@RequestMapping(value = "/api/counters", method = RequestMethod.GET, produces = {
	        "application/json" })
	public Counters getCounters(HttpServletRequest request, HttpServletResponse response) {
		return countersService.get();
	}

	@ResponseBody
	@RequestMapping(value = "/api/specialities", method = RequestMethod.GET, produces = {
	        "application/json" })
	public List<Speciality> getSpecialities(HttpServletRequest request,
	        HttpServletResponse response) {
		return specialityService.getAll();
	}

	@ResponseBody
	@RequestMapping(value = "/api/accountTypes", method = RequestMethod.GET, produces = {
	        "application/json" })
	public ResponseEntity getAccountTypes(HttpServletRequest request,
	        HttpServletResponse response) {
		logger.info("Fetching all accountTypes");
		List<AccountType> accountTypes = accountTypeService.findAll();
		logger.info("Returning accountTypes list of size {}", accountTypes.size());
		return new ResponseEntity<>(accountTypes, HttpStatus.OK);
	}

	@ResponseBody
	@RequestMapping(value = "/api/regions", method = RequestMethod.GET, produces = {
	        "application/json" })
	public List<District> getRegions(HttpServletRequest request, HttpServletResponse response) {
		return districtService.getAll();
	}

	@ResponseBody
	@RequestMapping(value = "/api/doctors/{doctor_id}", method = RequestMethod.GET, produces = {
	        "application/json" })
	public Doctor showDoctorById(HttpServletRequest request, HttpServletResponse response,
	        @PathVariable("doctor_id") String doctor_id) {
		Doctor doctor = doctorService.get(Long.parseLong(doctor_id));
		return doctor;
	}

	@ResponseBody
	@RequestMapping(value = "/api/alike/doctors/{doctor_id}", method = RequestMethod.GET, produces = {
	        "application/json" })
	public List<DoctorSimilar> showAlikeDoctors(HttpServletRequest request,
	        HttpServletResponse response, @PathVariable("doctor_id") String doctor_id) {
		return doctorShortService.getAlike(doctorService.get(Long.parseLong(doctor_id)));
	}

	@ResponseBody
	@RequestMapping(value = "/api/alike/clinics/{clinic_id}", method = RequestMethod.GET, produces = {
	        "application/json" })
	public List<ClinicSimilar> showAlikeClinics(HttpServletRequest request,
	        HttpServletResponse response, @PathVariable("clinic_id") String clinic_id) {
		return clinicSimilarService.getAlike(clinicService.get(Long.parseLong(clinic_id)));
	}

	@ResponseBody
	@RequestMapping(value = "/api/clinics/{clinic_id}", method = RequestMethod.GET, produces = {
	        "application/json" })
	public ResponseEntity showClinicById(HttpServletRequest request, HttpServletResponse response,
	        @PathVariable("clinic_id") String clinicId) {
		ClinicShortDTO clinic = clinicService.getIncomplete(Long.parseLong(clinicId));
		return new ResponseEntity<>(clinic, HttpStatus.OK);
	}

	@ResponseBody
	@RequestMapping(value = "/api/doctorsbyclinic/{clinic_id}", method = RequestMethod.GET, produces = {
	        "application/json" })
	public List<Doctor> showDoctorsByClinic(HttpServletRequest request,
	        HttpServletResponse response, @PathVariable("clinic_id") String clinic_id,
	        @RequestParam(value = "speciality", defaultValue = "all") String speciality_id) {
		// return doctorPriceService.getByClinicAndSpeciality(clinic_id,
		// speciality_id);
		return doctorService.getListByClinicAndSpeciality(clinic_id, speciality_id);
	}

	// @ResponseBody
	// @RequestMapping(value = "/api/schedule", method = RequestMethod.GET,
	// produces = {
	// "application/json" })
	// public List<Schedule> getScheduleByDoctorAndClinic(HttpServletRequest
	// request, HttpServletResponse response,
	// @RequestParam("clinic") String clinic_id,
	// @RequestParam(value = "doctor") String doctor_id) {
	// // return doctorPriceService.getByClinicAndSpeciality(clinic_id,
	// // speciality_id);
	//
	// return scheduleService.getAllByDoctorAndClinic(doctor_id, clinic_id);
	// }

	@ResponseBody
	@RequestMapping(value = "/api/schedule", method = RequestMethod.GET, produces = {
	        "application/json" })
	public List<Day> getMonthSchedule(HttpServletRequest request, HttpServletResponse response,
	        @RequestParam(value = "doctorprofile_id") String doctorProfileId,
	        @RequestParam(value = "month") int month, @RequestParam(value = "year") int year) {
		// We need this because momentjs in the frontend uses 0-11 as month
		// numbers,
		// and it's better to encapsulate it here to avoid confusing for a
		// frontend developer
		month++;
		List<Day> sch = scheduleService.getMonthSchedule(doctorProfileId, month, year, null);
		return sch;
	}

	@ResponseBody
	@RequestMapping(value = "/api/getScheduleForClinicDoctor", method = RequestMethod.GET, consumes = {
	        "application/json" }, produces = { "application/json" })
	public ResponseEntity getDoctorClinicSchedule(HttpServletRequest request,
	        HttpServletResponse response,
	        @RequestParam(value = "clinicId", defaultValue = "-1") String clinicId,
	        @RequestParam(value = "doctorId", defaultValue = "-1") String doctorId,
	        @RequestParam(value = "month", defaultValue = "") String month,
	        @RequestParam(value = "year", defaultValue = "") String year) {

		logger.info("Schedule requested for month {} year {} doctorId {} clinicId {}", month, year,
		        doctorId, clinicId);
		List<Day> monthSchedule = new ArrayList<Day>();
		// try {
		if (month.matches("[0-9]+") && year.matches("[0-9]+") && doctorId.matches("[0-9]+")
		    && clinicId.matches("[0-9]+")) {
			Integer monthNumber = Integer.parseInt(month);

			Integer yearNumber = Integer.parseInt(year);
			// We need this because momentjs in the frontend uses 0-11 as
			// month
			// numbers.
			monthNumber++;
			Long doctorIdParsed = Long.parseLong(doctorId);
			Long clinicIdParsed = Long.parseLong(clinicId);
			monthSchedule = scheduleService.getMonthScheduleClinicIdDoctorId(clinicIdParsed,
			        doctorIdParsed, monthNumber, yearNumber);
			logger.info("Successfully computed schedule for month {} year {} doctorId {} clinicId",
			        month, year, doctorId, clinicId);
			return new ResponseEntity<>(monthSchedule, HttpStatus.OK);
		} else {
			return new ResponseEntity<>(monthSchedule, HttpStatus.UNPROCESSABLE_ENTITY);
		}
	}

	@ResponseBody
	@RequestMapping(value = "/api/alike/schedule", method = RequestMethod.GET, produces = {
	        "application/json" })
	public List<DoctorSchedule> getAlikeSchedules(HttpServletRequest request,
	        HttpServletResponse response, @RequestParam("clinic") String clinic_id,
	        @RequestParam(value = "doctor") String doctor_id,
	        @RequestParam(value = "speciality") String speciality_id,
	        @RequestParam(value = "date") @DateTimeFormat(pattern = "yyyy-MM-dd-hh:mm") Date date) {
		// return doctorPriceService.getByClinicAndSpeciality(clinic_id,
		// speciality_id);
		List<DoctorSchedule> sch = doctorPriceService.getByClinicSpecialitySchedule(clinic_id,
		        doctor_id, speciality_id, date);
		return sch;
	}

	@ResponseBody
	@RequestMapping(value = "/api/search/discounts", method = RequestMethod.GET, produces = {
	        "application/json" })
	public Results getDiscounts(HttpServletRequest request, HttpServletResponse response,
	        @RequestParam(value = "clinic", defaultValue = "all") String clinic_id,
	        @RequestParam(value = "speciality", defaultValue = "all") String speciality_id,
	        @RequestParam(value = "region", defaultValue = "all") String region_id,
	        @RequestParam(value = "page", defaultValue = "1") int page) {
		return discountService.getByClinicAndSpecialityAndRegion(clinic_id, speciality_id,
		        region_id, Constants.PAGE_SIZE, page);
	}

	@ResponseBody
	@RequestMapping(value = "/api/schedule_appointment", method = RequestMethod.POST, produces = {
	        "application/json" }, consumes = { "application/json" })
	public ResponseEntity saveAppointment(HttpServletRequest request, HttpServletResponse response,
	        @RequestBody Appointment appointment) {
		Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		if (principal instanceof UserDetails) {
			String username = ((UserDetails) principal).getUsername();
			try {
				if (appointment.getId() != null) {
					logger.info("User {} requested editing appointment with id {}", username,
							appointment.getId());
					Appointment appointmentEdited = appointmentService.edit(appointment, ((User) principal).getClinic_id());
					logger.info("Successfully edited appointment with id {} by logged in user {}",
							appointmentEdited.getId(), username);
					return new ResponseEntity<>(appointmentEdited, HttpStatus.OK);
				} else {
					logger.info("Creating new appointment requested by logged in user {}",
							appointment.toString(), username);
					Appointment appointmentCreated = appointmentService.create(appointment);
					logger.info("Successfully created appointment with id {} by logged in user {}",
							appointmentCreated.getId(), username);
					return new ResponseEntity<>(appointmentCreated, HttpStatus.OK);
				}
			} catch (IllegalDataException e) {
				logger.info("Unable to save appointment by logged in user {}, errors: {}", username,
						e.getCauses());
				return new ResponseEntity<>(e.getCauses(), HttpStatus.UNPROCESSABLE_ENTITY);
			}


		} else {
			logger.info("Creating new appointment {} requested by anonimous user",
			        appointment.toString());
			if (appointment.getId() != null) {
				logger.info("User not authorized to alter existing appointment with id {}",
				        appointment.getId());
				return new ResponseEntity<>(Arrays.asList("Error saving existing appointment"),
				        HttpStatus.FORBIDDEN);
			}
			try {
				appointmentService.create(appointment);
			} catch (IllegalDataException e) {
				logger.info("Unable to create new appointment by anonimous user, errors: {}",
				        e.getCauses());
				return new ResponseEntity<>(e.getCauses(), HttpStatus.UNPROCESSABLE_ENTITY);
			}
			logger.info("Successfully saved new appointment by anonimous user");
			return new ResponseEntity<>(Arrays.asList("Saved successfully"), HttpStatus.OK);
		}
	}

	@ResponseBody
	@RequestMapping(value = "/api/inscompanies", method = RequestMethod.GET, produces = {
	        "application/json" })
	public ResponseEntity getInsuranceCompanies(HttpServletRequest request,
	        HttpServletResponse response,
	        @RequestParam(value = "clinicId", defaultValue = "-1") String clinicId,
	        @RequestParam(value = "self", defaultValue = "false") String self) {
		long clinicIdParse = Long.parseLong(clinicId);
		List<InsuranceCompany> insuranceCompanies = new ArrayList<>();
		Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		if (clinicIdParse > -1) {
			logger.info("Requested insurance companies for clinic ID {}", clinicIdParse);
			insuranceCompanies = insuranceCompanyService.getByClinicId(clinicIdParse);
		} else if (self.equals("true") && principal instanceof UserDetails) {
			clinicIdParse = ((User) principal).getClinic_id();
			logger.info("Requested insurance companies for clinic ID {}", clinicIdParse);
			insuranceCompanies = insuranceCompanyService.getByClinicId(clinicIdParse);
		} else {
			logger.info("Requested all insurance companies");
			insuranceCompanies = insuranceCompanyService.getAll();
		}
		logger.info("Returning list of insurance companies of size {}", insuranceCompanies.size());
		return new ResponseEntity<>(insuranceCompanies, HttpStatus.OK);
	}

	@ResponseBody
	@RequestMapping(value = "/api/register", method = RequestMethod.POST, consumes = {
	        "application/json" }, produces = { "application/json" })
	public ResponseEntity register(HttpServletRequest request, HttpServletResponse response,
	        @RequestBody ClinicUserDTO clinicReg) {
		if (clinicReg != null && clinicReg.getClinic() != null && clinicReg.getUser() != null) {
			try {
				logger.info("Creation of new clinic requested {} with login {}",
				        clinicReg.getClinic().getCommercial_name(), clinicReg.getUser().getEmail());
				clinicService.createClinicUser(clinicReg, null, false);
			} catch (IllegalDataException e) {
				logger.warn("Wrong data received: {}", e.getCauses().toArray());
				return new ResponseEntity<>(e.getCauses(), HttpStatus.UNPROCESSABLE_ENTITY);
			}
			logger.info("Creation of new clinic {} and new user {} successful",
			        clinicReg.getClinic().getCommercial_name(), clinicReg.getUser().getEmail());
			return new ResponseEntity<>(new int[0], HttpStatus.OK);
		} else if (clinicReg.getClinic() == null) {
			logger.warn("Clinic registration data cannot be null");
			return new ResponseEntity<>(HttpStatus.UNPROCESSABLE_ENTITY);
		} else if (clinicReg.getUser() == null) {
			logger.warn("User registration data cannot be null");
			return new ResponseEntity<>(HttpStatus.UNPROCESSABLE_ENTITY);
		} else {
			logger.warn("Registration data cannot be null");
			return new ResponseEntity<>(HttpStatus.UNPROCESSABLE_ENTITY);
		}
	}

	// TODO(ademshin): add redirect to success and thank you page instead of
	// main page.
	@RequestMapping(value = "/api/saveReview", method = RequestMethod.POST, consumes = {
	        "application/json;charset=UTF-8" })
	public ResponseEntity saveReview(HttpServletRequest request, HttpServletResponse response,
	        @RequestBody ReviewDTO reviewDto) {
		try {
			reviewService.save(reviewDto);
		} catch (IllegalDataException e) {
			return new ResponseEntity<>(e.getCauses(), HttpStatus.UNPROCESSABLE_ENTITY);
		}
		return new ResponseEntity<>("", HttpStatus.OK);
	}

	/**
	 * This is the method that supports sending message to our emails from the form on the site.
	 */
	@RequestMapping(value = "/api/sendMessage", method = RequestMethod.POST, consumes = {
			"application/json;charset=UTF-8" })
	public ResponseEntity sendEmailToUs(HttpServletRequest request, HttpServletResponse response,
									 @RequestBody EmailMessage emailMessage) {
		try {
			emailService.sendEmailToUs(emailMessage);
		} catch (MessagingException e) {
			logger.warn("Error sending message to us from the online form: {}", e.getMessage());
			return new ResponseEntity<>("", HttpStatus.SERVICE_UNAVAILABLE);
		} catch (IllegalDataException e) {
			logger.warn("Error sending message to us from the online form: wrong input data");
			return new ResponseEntity<>(e.getCauses(), HttpStatus.UNPROCESSABLE_ENTITY);
		} catch (IOException e) {
			logger.warn("Error sending message to us from the online form: {}", e.getMessage());
			return new ResponseEntity<>("", HttpStatus.SERVICE_UNAVAILABLE);
		}
		return new ResponseEntity<>("", HttpStatus.OK);
	}
}
