package com.demshin.medpro.controller;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.mail.MessagingException;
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
import com.demshin.medpro.entities.Clinic;
import com.demshin.medpro.entities.ClinicSuperuser;
import com.demshin.medpro.entities.Option;
import com.demshin.medpro.entities.User;
import com.demshin.medpro.exception.IllegalDataException;
import com.demshin.medpro.service.AppointmentService;
import com.demshin.medpro.service.ClinicService;
import com.demshin.medpro.service.DoctorProfileService;
import com.demshin.medpro.service.DoctorService;
import com.demshin.medpro.service.PatientService;
import com.demshin.medpro.service.ScheduleService;
import com.demshin.medpro.service.SpecialityService;
import com.demshin.medpro.service.UserService;

/**
 * Handles requests for the application home page.
 */

@Controller
public class SuperuserRestController {

	private static final Logger logger = LoggerFactory.getLogger(SuperuserRestController.class);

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
	UserService userService;

	@Autowired
	AppointmentService appointmentService;

	@Autowired
	PatientService patientService;

	@ResponseBody
	@RequestMapping(value = "/api/getClinic", method = RequestMethod.GET, produces = {
	        "application/json" })
	public ResponseEntity getClinicInfo(
	        @RequestParam(value = "id", defaultValue = "-1") String clinicId,
	        HttpServletRequest request, HttpServletResponse response) {
		Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		if (principal instanceof UserDetails) {
			UserDetails userDetails = (UserDetails) principal;
			String username = userDetails.getUsername();
			logger.info("Clinic id {} info details requested by logged in user {}", clinicId,
			        username);
			boolean isAdmin = false;
			Collection<? extends GrantedAuthority> authorities = userDetails.getAuthorities();
			for (GrantedAuthority grantedAuthority : authorities) {
				if (grantedAuthority.getAuthority().equals("ROLE_ADMIN")) {
					isAdmin = true;
					break;
				}
			}
			if (isAdmin) {
				ClinicUserDTO clinic = clinicService.getClinicUser(Long.parseLong(clinicId));
				logger.info("Returning clinic id {} info details by logged in user {}", clinicId,
				        username);
				return new ResponseEntity<>(clinic, HttpStatus.OK);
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
	@RequestMapping(value = "/api/saveClinic", method = RequestMethod.POST, consumes = {
	        "application/json" }, produces = { "application/json" })
	public ResponseEntity saveClinicUser(HttpServletRequest request, HttpServletResponse response,
	        @RequestBody ClinicUserDTO clinicUserDTO) {
		Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		if (principal instanceof UserDetails) {
			UserDetails userDetails = (UserDetails) principal;

			String username = userDetails.getUsername();
			logger.info("Clinic saving requested by logged in user {}", username);
			boolean isAdmin = false;
			Collection<? extends GrantedAuthority> authorities = userDetails.getAuthorities();
			for (GrantedAuthority grantedAuthority : authorities) {
				if (grantedAuthority.getAuthority().equals("ROLE_ADMIN")) {
					isAdmin = true;
					break;
				}
			}
			Map<String, Object> clinics = new HashMap<>();
			if (isAdmin) {
				try {
					Clinic saved = clinicService.saveClinicUser(clinicUserDTO, userDetails, true);
					clinics = clinicService.getListForSuperuser(saved.getClinic_id(), -1L, -1L, -1L,
					        "all", "all", "all", "all", "all", "all", "commercial_name", 1, "all",
					        "all");
					List<ClinicSuperuser> resultList = (List<ClinicSuperuser>) clinics
					        .get("resultSet");
					ClinicSuperuser result = resultList.get(0);
					logger.info("Successfully saved Clinic by logged in user {}", username);
					return new ResponseEntity<>(result, HttpStatus.OK);
				} catch (IllegalDataException e) {
					logger.info("Unable to save Clinic by logged in user {}", username);
					return new ResponseEntity<>(e.getCauses(), HttpStatus.UNPROCESSABLE_ENTITY);
				}

			} else {
				logger.info("User {} is not authorized to alter this clinic", username);
			}

		} else {
			logger.warn("Principal is anonimous, not autorized");
		}
		return new ResponseEntity<>(HttpStatus.FORBIDDEN);
	}

	@ResponseBody
	@RequestMapping(value = "/api/createClinic", method = RequestMethod.POST, consumes = {
	        "application/json" }, produces = { "application/json" })
	public ResponseEntity createClinicUser(HttpServletRequest request, HttpServletResponse response,
	        @RequestBody ClinicUserDTO clinicUserDTO) {
		Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		if (principal instanceof UserDetails) {
			UserDetails userDetails = (UserDetails) principal;

			String username = userDetails.getUsername();
			logger.info("Clinic creating requested by logged in user {}", username);
			boolean isAdmin = false;
			Collection<? extends GrantedAuthority> authorities = userDetails.getAuthorities();
			for (GrantedAuthority grantedAuthority : authorities) {
				if (grantedAuthority.getAuthority().equals("ROLE_ADMIN")) {
					isAdmin = true;
					break;
				}
			}

			Map<String, Object> clinics = new HashMap<>();
			if (isAdmin) {
				try {
					Clinic saved = clinicService.createClinicUser(clinicUserDTO, userDetails, true);
					clinics = clinicService.getListForSuperuser(saved.getClinic_id(), -1L, -1L, -1L,
					        "all", "all", "all", "all", "all", "all", "commercial_name", 1, "all",
					        "all");
					List<ClinicSuperuser> resultList = (List<ClinicSuperuser>) clinics
					        .get("resultSet");
					ClinicSuperuser result = resultList.get(0);
					logger.info("Successfully created Clinic by logged in user {}", username);
					return new ResponseEntity<>(result, HttpStatus.OK);
				} catch (IllegalDataException e) {
					logger.info("Unable to create Clinic by logged in user {}", username);
					return new ResponseEntity<>(e.getCauses(), HttpStatus.UNPROCESSABLE_ENTITY);
				}

			} else {
				logger.info("User {} is not authorized to create this clinic", username);
			}

		} else {
			logger.warn("Principal is anonimous, not autorized");
		}
		return new ResponseEntity<>(HttpStatus.FORBIDDEN);
	}

	@ResponseBody
	@RequestMapping(value = "/api/superuser/clinics", method = RequestMethod.GET, produces = {
	        "application/json" })
	public ResponseEntity getClinics(HttpServletRequest request, HttpServletResponse response,
	        @RequestParam(value = "clinicId", defaultValue = "-1") String clinicId,
	        @RequestParam(value = "specialityId", defaultValue = "-1") String specialityId,
	        @RequestParam(value = "regionId", defaultValue = "-1") String regionId,
	        @RequestParam(value = "accountTypeId", defaultValue = "-1") String accountTypeId,
	        @RequestParam(value = "page", defaultValue = "1") int page,
	        @RequestParam(value = "state", defaultValue = "all") String state,
	        @RequestParam(value = "editedProfile", defaultValue = "all") String editedProfile,
	        @RequestParam(value = "inactivefor10days", defaultValue = "all") String inactivefor10days,
	        @RequestParam(value = "visitedProfile", defaultValue = "all") String visitedProfile,
	        @RequestParam(value = "createdBy", defaultValue = "all") String createdBy,
	        @RequestParam(value = "paidAccount", defaultValue = "all") String paidAccount,
	        @RequestParam(value = "orderBy", defaultValue = "commercial_name") String orderBy,
	        @RequestParam(value = "beginning", defaultValue = "all") String beginning,
	        @RequestParam(value = "end", defaultValue = "all") String end) {
		Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		if (principal instanceof UserDetails) {
			UserDetails principalUserDetails = (UserDetails) principal;
			String username = principalUserDetails.getUsername();
			logger.info("List of clinics requested by superuser panel with logged in user " + "{}",
			        username);
			Map<String, Object> clinics = clinicService.getListForSuperuser(
			        Long.parseLong(clinicId), Long.parseLong(specialityId),
			        Long.parseLong(regionId), Long.parseLong(accountTypeId), state, createdBy,
			        inactivefor10days, editedProfile, visitedProfile, paidAccount, orderBy, page,
			        beginning, end);
			Map<String, Object> queryParams = new HashMap<>();
			queryParams.put("clinicId", clinicId);
			queryParams.put("specialityId", specialityId);
			queryParams.put("regionId", regionId);
			queryParams.put("accountTypeId", accountTypeId);
			queryParams.put("state", state);
			queryParams.put("editedProfile", editedProfile);
			queryParams.put("visitedProfile", visitedProfile);
			queryParams.put("inactivefor10days", inactivefor10days);
			queryParams.put("createdBy", createdBy);
			queryParams.put("paidAccount", paidAccount);
			queryParams.put("orderBy", orderBy);
			queryParams.put("beginning", beginning);
			queryParams.put("end", end);
			clinics.put("queryParams", queryParams);
			logger.info("Returning clinics list requested by logged in user {}", username);
			return new ResponseEntity<>(clinics, HttpStatus.OK);
		} else {
			logger.info("Principal is anonimous or not authorized");
			return new ResponseEntity<>(HttpStatus.FORBIDDEN);
		}
	}

	@ResponseBody
	@RequestMapping(value = "/api/superuser/deleteClinic", method = RequestMethod.DELETE, produces = {
	        "application/json" })
	public ResponseEntity deleteClinic(HttpServletRequest request, HttpServletResponse response,
	        @RequestParam(value = "id", defaultValue = "-1") String clinicId) {
		Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		if (principal instanceof UserDetails) {
			UserDetails userDetails = (UserDetails) principal;
			String username = userDetails.getUsername();
			logger.info("Deleting Clinic id {} requested by logged in user {}", clinicId, username);
			boolean isAdmin = false;
			Collection<? extends GrantedAuthority> authorities = userDetails.getAuthorities();
			for (GrantedAuthority grantedAuthority : authorities) {
				if (grantedAuthority.getAuthority().equals("ROLE_ADMIN")) {
					isAdmin = true;
					break;
				}
			}
			if (isAdmin) {
				try {
					clinicService.delete(Long.parseLong(clinicId),
					        ((User) userDetails).getUser_id());
				} catch (NumberFormatException | IllegalDataException e) {
					e.printStackTrace();
					return new ResponseEntity<>("", HttpStatus.UNPROCESSABLE_ENTITY);
				}
				logger.info("Successfully deleted clinic {} by user {}", clinicId, username);
				return new ResponseEntity<>("", HttpStatus.OK);
			}
		}
		logger.info("Principal is anonimous or not authorized");
		return new ResponseEntity<>(HttpStatus.FORBIDDEN);

	}

	@ResponseBody
	@RequestMapping(value = "/api/superuser/setPackage", method = RequestMethod.POST, produces = {
	        "application/json" })
	public ResponseEntity changePackage(HttpServletRequest request, HttpServletResponse response,
	        @RequestParam(value = "clinicId", defaultValue = "-1") String clinicId,
	        @RequestParam(value = "accountTypeId", defaultValue = "-1") String accountTypeId,
	        @RequestParam(value = "validity", defaultValue = "all") String validity) {
		Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		if (principal instanceof UserDetails) {
			UserDetails userDetails = (UserDetails) principal;
			String username = userDetails.getUsername();
			logger.info(
			        "Setting package id {} valid till {} for Clinic id {} requested by logged in user {}",
			        accountTypeId, validity, clinicId, username);
			boolean isAdmin = false;
			Collection<? extends GrantedAuthority> authorities = userDetails.getAuthorities();
			for (GrantedAuthority grantedAuthority : authorities) {
				if (grantedAuthority.getAuthority().equals("ROLE_ADMIN")) {
					isAdmin = true;
					break;
				}
			}
			if (isAdmin) {

				try {
					clinicService.changePackage(Long.parseLong(clinicId),
					        ((User) userDetails).getUser_id(), Long.parseLong(accountTypeId),
					        validity);
				} catch (NumberFormatException | IllegalDataException e) {
					e.printStackTrace();
					return new ResponseEntity<>("", HttpStatus.UNPROCESSABLE_ENTITY);
				}
				logger.info("Successfully changed package for clinic {} by user {}", clinicId,
				        username);
				Map<String, Object> clinics = new HashMap<>();
				clinics = clinicService.getListForSuperuser(Long.parseLong(clinicId), -1L, -1L, -1L,
				        "all", "all", "all", "all", "all", "all", "commercial_name", 1, "all",
				        "all");
				List<ClinicSuperuser> resultList = (List<ClinicSuperuser>) clinics.get("resultSet");
				ClinicSuperuser result = resultList.get(0);
				return new ResponseEntity<>(result, HttpStatus.OK);
			}
		}
		logger.info("Principal is anonimous or not authorized");
		return new ResponseEntity<>(HttpStatus.FORBIDDEN);
	}

	/*
	 * Returns list of Patient names filtered with substring in the patients's
	 * name.
	 */
	@ResponseBody
	@RequestMapping(value = "/api/findClinicByName", method = RequestMethod.GET, produces = {
	        "application/json" })
	public ResponseEntity findClinicByName(HttpServletRequest request, HttpServletResponse response,
	        @RequestParam(value = "input", defaultValue = "") String input) {
		Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		if (principal instanceof UserDetails) {
			String username = ((UserDetails) principal).getUsername();
			logger.info("Clinic names for input {} requested by logged in user {}", input,
			        username);
			List<Option> names = new ArrayList<Option>();
			if (input.trim().length() > 0) {
				names = clinicService.getClinicNames(input);
			}
			logger.info(
			        "Returning clinic names list of size {} for input {} requested by logged in user {}",
			        names.size(), input, username);
			return new ResponseEntity<>(names, HttpStatus.OK);
		} else {
			logger.warn("Principal is anonimous, not autorized");
			return new ResponseEntity<>(HttpStatus.FORBIDDEN);
		}
	}

	@ResponseBody
	@RequestMapping(value = "/api/sendMailWithPassword", method = RequestMethod.POST, produces = {
	        "application/json" })
	public ResponseEntity sendMailWithPassword(HttpServletRequest request,
	        HttpServletResponse response,
	        @RequestParam(value = "email", defaultValue = "") String email,
	        @RequestParam(value = "clinicId", defaultValue = "-1") String clinicId, Locale locale) {
		Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		if (principal instanceof UserDetails) {
			UserDetails userDetails = (UserDetails) principal;
			String username = userDetails.getUsername();
			logger.info("Password reset for email {}, clinic id {} requested by logged in user {}",
			        email, clinicId, username);
			boolean isAdmin = false;
			Collection<? extends GrantedAuthority> authorities = userDetails.getAuthorities();
			for (GrantedAuthority grantedAuthority : authorities) {
				if (grantedAuthority.getAuthority().equals("ROLE_ADMIN")) {
					isAdmin = true;
					break;
				}
			}
			if (isAdmin) {
				try {
					userService.generateAndSendPassword(Long.parseLong(clinicId), email, locale);
				} catch (IllegalDataException e) {
					e.printStackTrace();
					return new ResponseEntity<>("", HttpStatus.UNPROCESSABLE_ENTITY);
				} catch (NumberFormatException e) {
					e.printStackTrace();
					return new ResponseEntity<>("", HttpStatus.UNPROCESSABLE_ENTITY);
				} catch (MessagingException e) {
					e.printStackTrace();
					return new ResponseEntity<>("Error sending mail",
					        HttpStatus.UNPROCESSABLE_ENTITY);
				}

				logger.info(
				        "Password reset successful for email {}, clinic id {} requested by logged in user {}",
				        email, clinicId, username);
				return new ResponseEntity<>("", HttpStatus.OK);
			}

		}
		logger.warn("Principal is anonimous, not autorized");
		return new ResponseEntity<>(HttpStatus.FORBIDDEN);

	}

	@ResponseBody
	@RequestMapping(value = "/api/sendInvitationEmail", method = RequestMethod.POST, produces = {
			"application/json" })
	public ResponseEntity sendInvitationEmail(HttpServletRequest request,
											   HttpServletResponse response,
	        @RequestParam(value = "email", defaultValue = "") String email,
											   @RequestParam(value = "clinicId", defaultValue = "-1") String clinicId, Locale locale) {
		Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		if (principal instanceof UserDetails) {
			UserDetails userDetails = (UserDetails) principal;
			String username = userDetails.getUsername();
			logger.info("Invitation email send request for clinic id {} requested by logged in user {}", clinicId, username);
			boolean isAdmin = false;
			Collection<? extends GrantedAuthority> authorities = userDetails.getAuthorities();
			for (GrantedAuthority grantedAuthority : authorities) {
				if (grantedAuthority.getAuthority().equals("ROLE_ADMIN")) {
					isAdmin = true;
					break;
				}
			}
			if (isAdmin) {
				try {
					userService.sendInvitationEmail(Long.parseLong(clinicId), email, locale);
				} catch (IllegalDataException e) {
					e.printStackTrace();
					return new ResponseEntity<>("", HttpStatus.UNPROCESSABLE_ENTITY);
				} catch (NumberFormatException e) {
					e.printStackTrace();
					return new ResponseEntity<>("", HttpStatus.UNPROCESSABLE_ENTITY);
				} catch (MessagingException e) {
					e.printStackTrace();
					return new ResponseEntity<>("Error sending mail",
							HttpStatus.UNPROCESSABLE_ENTITY);
				}

				logger.info(
						"Sent invitation email for clinic id {} requested by logged in user {}",
						clinicId, username);
				return new ResponseEntity<>("", HttpStatus.OK);
			}

		}
		logger.warn("Principal is anonimous, not autorized");
		return new ResponseEntity<>(HttpStatus.FORBIDDEN);

	}

}
