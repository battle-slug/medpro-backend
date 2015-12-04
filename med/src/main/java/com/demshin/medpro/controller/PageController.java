package com.demshin.medpro.controller;

import java.util.HashMap;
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
import org.springframework.web.bind.annotation.RequestParam;

import com.demshin.medpro.entities.Counters;
import com.demshin.medpro.entities.District;
import com.demshin.medpro.entities.Results;
import com.demshin.medpro.entities.Speciality;
import com.demshin.medpro.service.ClinicService;
import com.demshin.medpro.service.CountersService;
import com.demshin.medpro.service.DistrictService;
import com.demshin.medpro.service.DoctorService;
import com.demshin.medpro.service.SpecialityService;
import com.demshin.medpro.util.ReactRenderer;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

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

	@Autowired
	ReactRenderer react;

	@RequestMapping(value = "/", method = RequestMethod.GET)
	public String showIndex(Locale locale, Model model) throws JsonProcessingException {
		logger.info("Welcome home! The client locale is {}.", locale);
		prepareSpecialitiesList();
		prepareDistrictsList();
		prepareCounters();
		return "index";
	}

	@RequestMapping(value = "/doctors/speciality/{speciality_id}/region/{region_id}", params = { "kids", "home",
			"page", "orderBy" }, method = RequestMethod.GET, produces = { "application/json" })
	public String showDoctorsBySpecialityAndRegion(Locale locale, Model model,
			@PathVariable("speciality_id") String speciality_id, @PathVariable("region_id") String region_id,
			@RequestParam(value = "kids", defaultValue = "false") boolean kids,
			@RequestParam(value = "home", defaultValue = "false") boolean home, @RequestParam(value = "page") int page,
			@RequestParam(value = "orderBy") String orderBy) {
		logger.info("Welcome home! The client locale is {}.", locale);
		return "doctors";
	}

}
