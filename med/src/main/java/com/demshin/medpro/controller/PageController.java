package com.demshin.medpro.controller;

import java.util.List;
import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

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

@Controller
public class PageController {
	private static final Logger logger = LoggerFactory.getLogger(PageController.class);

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

//	@ModelAttribute("doctors")
//	public List<Doctor> prepareDoctorsListByFilter(Long region_id, Long speciality_id) {
//		return docService.getDoctorsByFilter(region_id, speciality_id, 1);
//	}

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

}
