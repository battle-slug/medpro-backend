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

import com.demshin.medpro.entities.District;
import com.demshin.medpro.entities.Speciality;
import com.demshin.medpro.service.DistrictService;
import com.demshin.medpro.service.SpecialityService;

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
	SpecialityService specService;
	
	@Autowired
	DistrictService distService;
	
	@ModelAttribute("specialities")
    public List<Speciality> prepareSpecialitiesList() {
        return specService.getAll();
    }
	
	@ModelAttribute("districts")
    public List<District> prepareDistrictsList() {
        return distService.getAll();
    }
	
	@RequestMapping(value = "/", method = RequestMethod.GET)
	public String showIndex(Locale locale, Model model) {
		logger.info("Welcome home! The client locale is {}.", locale);
		prepareSpecialitiesList();
		prepareDistrictsList();
		return "index";
	}
}
