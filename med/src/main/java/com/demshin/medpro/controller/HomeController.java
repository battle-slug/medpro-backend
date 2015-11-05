package com.demshin.medpro.controller;

import java.util.List;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.demshin.medpro.entities.Clinic;
import com.demshin.medpro.entities.Counters;
import com.demshin.medpro.entities.District;
import com.demshin.medpro.entities.Doctor;
import com.demshin.medpro.entities.Speciality;
import com.demshin.medpro.service.ClinicService;
import com.demshin.medpro.service.CountersService;
import com.demshin.medpro.service.DistrictService;
import com.demshin.medpro.service.DoctorService;
import com.demshin.medpro.service.SpecialityService;
import com.demshin.medpro.util.ReactRenderer;
import com.fasterxml.jackson.core.JsonProcessingException;

/**
 * Handles requests for the application home page.
 */

@Controller
public class HomeController {

	private static final Logger logger = LoggerFactory.getLogger(HomeController.class);

	/**
	 * Simply selects the home view to render by returning its name.
	 */

	@Autowired
	CountersService countersService;

	@Autowired
	SpecialityService specService;

	@Autowired
	DistrictService distService;

	@Autowired
	DoctorService docService;

	@Autowired
	ClinicService clinService;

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

	@ModelAttribute("doctors")
	public List<Doctor> prepareDoctorsListByFilter(Long region_id, Long speciality_id) {
		return docService.getDoctorsByFilter(region_id, speciality_id);
	}

	@Autowired
	ReactRenderer react;

	@RequestMapping(value = "/", method = RequestMethod.GET)
	public String showIndex(Locale locale, Model model) throws JsonProcessingException {
		logger.info("Welcome home! The client locale is {}.", locale);
		// List<Clinic> clinics = clinService.getAll();
		prepareSpecialitiesList();
		prepareDistrictsList();
		prepareCounters();
		// String clinicList = react.renderClinicBox(clinics);
		// ObjectMapper mapper = new ObjectMapper();
		// String data = mapper.writeValueAsString(clinics);
		// model.addAttribute("clinics", clinicList);
		// model.addAttribute("data", data);
		return "index";
	}

	@ResponseBody
	@RequestMapping(value = "/api/doctors/speciality/{speciality_id}", method = RequestMethod.GET, produces = {
			"application/json" })
	public List<Doctor> showDoctorsBySpeciality(HttpServletRequest request, HttpServletResponse response,
			@PathVariable("speciality_id") String speciality_id) {
		return docService.getDoctorsByFilter(null, Long.parseLong(speciality_id));
	}

	@ResponseBody
	@RequestMapping(value = "/api/doctors/speciality/{speciality_id}/region/{region_id}", method = RequestMethod.GET, produces = {
			"application/json" })
	public List<Doctor> showDoctorsBySpecialityAndRegion(HttpServletRequest request, HttpServletResponse response,
			@PathVariable("speciality_id") String speciality_id, @PathVariable("region_id") String region_id) {
		return docService.getDoctorsByFilter(Long.parseLong(region_id), Long.parseLong(speciality_id));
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

	@RequestMapping(value = "/doctors/{doctor_id}", method = RequestMethod.GET)
	public String showDoctorById(@PathVariable("doctor_id") String doctor_id, Locale locale, Model model) {

		return null;
	}

	@ResponseBody
	@RequestMapping(value = "/clinics/{clinic_id}", method = RequestMethod.GET, produces = { "application/json" })
	public Clinic showClinicById(HttpServletRequest request, HttpServletResponse response,
			@PathVariable("clinic_id") String clinic_id) {
		return clinService.get(Long.parseLong(clinic_id));
	}
	//
	// @RequestMapping(value = {"/send"}, method = RequestMethod.POST)
	// public String saveEmployee(@ModelAttribute("appointmentrequest")
	// Appointment request,
	// final RedirectAttributes redirectAttributes) {
	// return null;
	// }

}
