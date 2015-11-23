package com.demshin.medpro.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.demshin.medpro.entities.Clinic;
import com.demshin.medpro.entities.Counters;
import com.demshin.medpro.entities.District;
import com.demshin.medpro.entities.Doctor;
import com.demshin.medpro.entities.Results;
import com.demshin.medpro.entities.Speciality;
import com.demshin.medpro.service.ClinicService;
import com.demshin.medpro.service.CountersService;
import com.demshin.medpro.service.DistrictService;
import com.demshin.medpro.service.DoctorService;
import com.demshin.medpro.service.SpecialityService;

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
	SpecialityService specService;

	@Autowired
	DistrictService distService;

	@Autowired
	DoctorService docService;

	@Autowired
	ClinicService clinService;
	
	@Autowired
	CountersService countersService;

	// @ResponseBody
	// @RequestMapping(value = "/api/doctors/speciality/{speciality_id}", method
	// = RequestMethod.GET, produces = {
	// "application/json" })
	// public Results showDoctorsBySpeciality(HttpServletRequest request,
	// HttpServletResponse response,
	// @PathVariable("speciality_id") String speciality_id) {
	// return docService.getDoctorsByFilter(null, Long.parseLong(speciality_id),
	// 1);
	// }

	// @ResponseBody
	// @RequestMapping(value =
	// "/api/doctors/speciality/{speciality_id}/region/{region_id}", method =
	// RequestMethod.GET, produces = {
	// "application/json" })
	// public Results showDoctorsBySpecialityAndRegion(HttpServletRequest
	// request, HttpServletResponse response,
	// @PathVariable("speciality_id") String speciality_id,
	// @PathVariable("region_id") String region_id) {
	// return docService.getDoctorsByFilter(Long.parseLong(region_id),
	// Long.parseLong(speciality_id), 1);
	// }

	// @ResponseBody
	// @RequestMapping(value =
	// "/api/doctors/speciality/{speciality_id}/region/{region_id}", params = {
	// "child", "home",
	// "page", "orderBy" }, method = RequestMethod.GET, produces = {
	// "application/json" })
	// public Results showDoctorsBySpecialityAndRegion(HttpServletRequest
	// request, HttpServletResponse response,
	// @PathVariable("speciality_id") String speciality_id,
	// @PathVariable("region_id") String region_id,
	// @RequestParam(value = "child") boolean child, @RequestParam(value =
	// "home") boolean home,
	// @RequestParam(value = "page") int page, @RequestParam(value = "orderBy")
	// String orderBy) {
	// return docService.getDoctorsByFilter(new HashMap<String, String>(),
	// Long.parseLong(speciality_id),
	// Long.parseLong(region_id), 2, Constants.ORDER_BY_RATING);
	// }

	@ResponseBody
	@RequestMapping(value = "/api/doctors/speciality/{speciality_id}/region/{region_id}", params = {
			"kids", "home", "page", "orderBy" }, method = RequestMethod.GET, produces = { "application/json" })
	public Results showDoctorsBySpecialityAndRegion(HttpServletRequest request, HttpServletResponse response,
			@PathVariable("speciality_id") String speciality_id, @PathVariable("region_id") String region_id,
			@RequestParam(value = "kids", defaultValue="false") boolean kids,
			@RequestParam(value = "home", defaultValue="false") boolean home, @RequestParam(value = "page") int page,
			@RequestParam(value = "orderBy") String orderBy) {
		Map params = new HashMap<String, Object>();
		Long specialityIdParsed = null;
		Long regionIdParsed = null;
		if (kids) {
			params.put("kids", kids);
		}
		if (home) {
			params.put("home", home);
		}
		if (speciality_id.matches("[0-9]+")) {
			specialityIdParsed = Long.parseLong(speciality_id);
		}
		if (region_id.matches("[0-9]+")) {
			regionIdParsed = Long.parseLong(region_id);
		}
		return docService.getDoctorsByFilter(params, specialityIdParsed, regionIdParsed, page,
				orderBy);
	}

	@ResponseBody
	@RequestMapping(value = "/api/clinics/speciality/{speciality_id}", method = RequestMethod.GET, produces = {
			"application/json" })
	public List<Clinic> showClinicsBySpeciality(HttpServletRequest request, HttpServletResponse response,
			@PathVariable("speciality_id") String speciality_id) {
		return clinService.getClinicsByFilter(null, Long.parseLong(speciality_id));
	}

	@ResponseBody
	@RequestMapping(value = "/api/clinics/speciality/{speciality_id}/region/{region_id}", method = RequestMethod.GET, produces = {
			"application/json" })
	public List<Clinic> showClinicsBySpecialityAndRegion(HttpServletRequest request, HttpServletResponse response,
			@PathVariable("speciality_id") String speciality_id, @PathVariable("region_id") String region_id) {
		return clinService.getClinicsByFilter(Long.parseLong(region_id), Long.parseLong(speciality_id));
	}
	
	@ResponseBody
	@RequestMapping(value = "/api/counters/", method = RequestMethod.GET, produces = {
			"application/json" })
	public Counters getCounters(HttpServletRequest request, HttpServletResponse response) {
		return countersService.get();
	}
	
	@ResponseBody
	@RequestMapping(value = "/api/specialities/", method = RequestMethod.GET, produces = {
			"application/json" })
	public List<Speciality> getSpecialities(HttpServletRequest request, HttpServletResponse response) {
		return specService.getAll();
	}
	
	@ResponseBody
	@RequestMapping(value = "/api/regions/", method = RequestMethod.GET, produces = {
			"application/json" })
	public List<District> getRegions(HttpServletRequest request, HttpServletResponse response) {
		return distService.getAll();
	}

	@ResponseBody
	@RequestMapping(value = "/api/doctors/{doctor_id}", method = RequestMethod.GET, produces = { "application/json" })
	public Doctor showDoctorById(HttpServletRequest request, HttpServletResponse response,
			@PathVariable("doctor_id") String doctor_id) {
		return docService.get(Long.parseLong(doctor_id));
	}

	@ResponseBody
	@RequestMapping(value = "/api/clinics/{clinic_id}", method = RequestMethod.GET, produces = { "application/json" })
	public Clinic showClinicById(HttpServletRequest request, HttpServletResponse response,
			@PathVariable("clinic_id") String clinic_id) {
		return clinService.get(Long.parseLong(clinic_id));
	}

}
