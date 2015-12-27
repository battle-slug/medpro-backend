package com.demshin.medpro.controller;

import java.util.List;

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
import com.demshin.medpro.entities.Price;
import com.demshin.medpro.entities.Results;
import com.demshin.medpro.entities.Speciality;
import com.demshin.medpro.service.ClinicService;
import com.demshin.medpro.service.CountersService;
import com.demshin.medpro.service.DistrictService;
import com.demshin.medpro.service.DoctorService;
import com.demshin.medpro.service.PriceService;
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
	SpecialityService specService;

	@Autowired
	PriceService priceService;

	@Autowired
	DistrictService distService;

	@Autowired
	DoctorService docService;

	@Autowired
	ClinicService clinService;

	@Autowired
	CountersService countersService;

	@ResponseBody
	@RequestMapping(value = "/api/search/doctors", method = RequestMethod.GET, produces = { "application/json" })
	public Results showDoctorsBySpecialityAndRegion(HttpServletRequest request, HttpServletResponse response,
			@RequestParam(value = "speciality", defaultValue = "all") String speciality_id,
			@RequestParam(value = "region", defaultValue = "all") String region_id,
			@RequestParam(value = "kids", defaultValue = "all") String kids,
			@RequestParam(value = "home", defaultValue = "all") String home,
			@RequestParam(value = "page", defaultValue = "1") int page,
			@RequestParam(value = "orderBy", defaultValue = "rating") String orderBy) {
		return docService.getDoctorsByFilter(speciality_id, region_id, kids, home, Constants.PAGE_SIZE, page, orderBy);
	}

	@ResponseBody
	@RequestMapping(value = "/api/search/clinics", method = RequestMethod.GET, produces = { "application/json" })
	public Results showClinicsBySpecialityAndRegion(HttpServletRequest request, HttpServletResponse response,
			@RequestParam(value = "speciality", defaultValue = "all") String speciality_id,
			@RequestParam(value = "region", defaultValue = "all") String region_id,
			@RequestParam(value = "network", defaultValue = "all", required = false) String network,
			@RequestParam(value = "page", defaultValue = "1", required = false) int page,
			@RequestParam(value = "orderBy", defaultValue = "rating", required = false) String orderBy) {
		return clinService.getClinicsByFilter(speciality_id, region_id, network, page, orderBy);
	}

	@ResponseBody
	@RequestMapping(value = "/api/counters/", method = RequestMethod.GET, produces = { "application/json" })
	public Counters getCounters(HttpServletRequest request, HttpServletResponse response) {
		return countersService.get();
	}

	@ResponseBody
	@RequestMapping(value = "/api/specialities/", method = RequestMethod.GET, produces = { "application/json" })
	public List<Speciality> getSpecialities(HttpServletRequest request, HttpServletResponse response) {
		return specService.getAll();
	}

	@ResponseBody
	@RequestMapping(value = "/api/regions/", method = RequestMethod.GET, produces = { "application/json" })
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

//	@ResponseBody
//	@RequestMapping(value = "/api/prices", method = RequestMethod.GET, produces = { "application/json" })
//	public List<Price> showPrices(HttpServletRequest request, HttpServletResponse response,
//			@RequestParam(value = "clinic", defaultValue = "all") String clinic_id,
//			@RequestParam(value = "region", defaultValue = "all") String region_id,
//			@RequestParam(value = "speciality", defaultValue = "all") String speciality_id) {
//		if (clinic_id.equals(Constants.ALL)) {
//			
//			List<Price> prices = priceService.getByRegionAndSpeciality(Long.parseLong(region_id), Long.parseLong(speciality_id));
//			System.out.println("Size of prices is "+ prices.size());
//			for (Price price : prices) {
//				System.out.println("price id "+ price.getPrice_id());
//			}
//			return prices; 
//		}
//		
//		List<Price> prices = priceService.getByClinic(Long.parseLong(clinic_id));
//		System.out.println("Size of prices is "+ prices.size());
//		for (Price price : prices) {
//			System.out.println("price id "+ price.getPrice_id());
//		}
//		return prices; 
//	}

}
