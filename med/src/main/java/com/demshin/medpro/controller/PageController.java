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
import org.springframework.web.bind.annotation.RequestParam;

import com.demshin.medpro.entities.Counters;
import com.demshin.medpro.entities.District;
import com.demshin.medpro.entities.InitialState;
import com.demshin.medpro.entities.Results;
import com.demshin.medpro.entities.Speciality;
import com.demshin.medpro.service.ClinicService;
import com.demshin.medpro.service.CountersService;
import com.demshin.medpro.service.DistrictService;
import com.demshin.medpro.service.DoctorService;
import com.demshin.medpro.service.SpecialityService;
import com.demshin.medpro.util.Constants;
import com.demshin.medpro.util.Paginator;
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

	@RequestMapping(value = "/search/doctors", method = RequestMethod.GET)
	public String showDoctorsBySpecialityAndRegion(Locale locale, Model model,
			@RequestParam(value = "speciality", defaultValue = "all") String speciality_id,
			@RequestParam(value = "region", defaultValue = "all") String region_id,
			@RequestParam(value = "kids", defaultValue = "all") String kids,
			@RequestParam(value = "home", defaultValue = "all") String home,
			@RequestParam(value = "page", defaultValue = "1") int page,
			@RequestParam(value = "orderBy", defaultValue = "rating") String orderBy) {
		Results results = docService.getDoctorsByFilter(speciality_id, region_id, kids, home, page, orderBy);
		model.addAttribute("doctors", results);
		InitialState initialState = new InitialState();
		initialState.setDoctors(results);
		initialState.setHome(home);
		initialState.setKids(kids);
		initialState.setOrderBy(orderBy);
		initialState.setNetwork(Constants.ALL);
		initialState.setRegionId(region_id);
		initialState.setSpecialityId(speciality_id);
		initialState.setSearchType("doctors");
		if (speciality_id.matches("[0-9]+")) {
			String specName = specService.get(Long.parseLong(speciality_id)).getSpecName();
			model.addAttribute("specName", specName);
			initialState.setSpecName(specName);
		}
		model.addAttribute("pages", Paginator.paginate(page, results.getMaxPage()));
		model.addAttribute("initialState", initialState);
		return "doctors";
	}

}
