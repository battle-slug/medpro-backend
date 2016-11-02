package com.demshin.medpro.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.demshin.medpro.dao.DoctorDao;
import com.demshin.medpro.dao.SpecialityDescriptionDao;
import com.demshin.medpro.dto.Results;
import com.demshin.medpro.entities.Doctor;
import com.demshin.medpro.entities.DoctorName;
import com.demshin.medpro.entities.Review;
import com.demshin.medpro.entities.SpecialityDescription;
import com.demshin.medpro.util.Constants;

@Service
@Transactional
public class DoctorServiceImpl implements DoctorService {

	@Autowired
	DoctorDao dao;

	@Autowired
	ClinicService clinService;

	@Autowired
	SpecialityDescriptionDao specDescDao;

	@Autowired
	ReviewService reviewService;

	@Autowired
	SpecialityService specialityService;

	public DoctorServiceImpl() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public Doctor create(Doctor doctor) {
		dao.create(doctor);
		return doctor;
	}

	@Override
	public Doctor get(Long id) {
		Doctor doctor = (Doctor) dao.find(id);
		List<Review> reviews = reviewService.getByDoctorId(id);
		doctor.setReviews(reviews);
		return doctor;
	}
	
	@Override
	public Doctor get(Long doctor_id, Long doctorprofile_id) {
		Doctor doctor = dao.find(doctor_id, doctorprofile_id);
		return doctor;
	}

	@Override
	public boolean delete(Long id) {
		Doctor tempDoc = (Doctor) dao.find(id);
		if (tempDoc != null) {
			dao.delete(tempDoc);
			return true;
		}
		return false;
	}

	@Override
	public Doctor edit(Doctor doctor) {
		dao.update(doctor);
		return doctor;
	}

	@Override
	public Results getDoctorsByFilter(String speciality, String region, String kids, String home, int pageSize,
			int pageNumber, String order) {
		Map params = new HashMap<String, Object>();
		Long speciality_id = null;
		Long region_id = null;
		SpecialityDescription specialityDesc = null;

		if (kids.equals(Constants.TRUE)) {
			params.put("kids", true);
		}
		if (home.equals(Constants.TRUE)) {
			params.put("home", true);
		}
		if (speciality.matches("[0-9]+")) {
			speciality_id = Long.parseLong(speciality);
			params.put(Constants.PARAM_SPECIALITY_ID, speciality_id);
			specialityDesc = specDescDao.getBySpecialityId(speciality_id);
		}
		if (region.matches("[0-9]+")) {
			region_id = Long.parseLong(region);
			params.put(Constants.PARAM_REGION_ID, region_id);
		}
		
		params.put(Constants.PARAM_PAGE_NUMBER, pageNumber);
		params.put(Constants.PARAM_PAGE_SIZE, Constants.PAGE_SIZE);
		params.put(Constants.PARAM_ORDER_BY, order);
		Map paramsForCount = new HashMap<String, Object>(params);
		
		List<Doctor> doctors = dao.getListBySpecialityRegion(params);
		long count = 0L;
		count = dao.countBySpecialityAndRegion(paramsForCount);

		// if (order.equals("price")) {
		// Comparator<Doctor> byPrice = (p, o) ->
		// p.getPrice().compareTo(o.getPrice());
		//
		// } else if (order.equals("reviews")) {
		// Comparator<Doctor> byReviews = (p, o) ->
		// p.getReviewsNumber().compareTo(o.getReviewsNumber());
		//
		// } else if (order.equals("rating")) {
		// Comparator<Doctor> byRating = (p, o) ->
		// p.getRating().compareTo(o.getRating());
		//
		// }
		// List<Price> prices = priceService.getByRegionAndSpeciality(params,
		// speciality_id, region_id, pageSize,
		// pageNumber, order);
		// System.out.println("Size of p is " + prices.size());
		// for (Price price : prices) {
		// Doctor doctor = price.getDoctor();
		// doctor.setPrice(price.getPrice());
		// if(!doctors.contains(doctor)) {
		// doctors.add(doctor);
		// }
		// }
		// System.out.println("Size of d is " + doctors.size());
		// if (region_id != null && speciality_id != null) {
		// list = (List<Doctor>) dao.getListBySpecialityAndRegion(params,
		// speciality_id, region_id, pageSize,
		// pageNumber, orderBy);
		// count = dao.countBySpecialityAndRegion(params, speciality_id,
		// region_id);
		// specialityDesc = specDescDao.getBySpecialityId(speciality_id);
		// } else if (region_id != null && speciality_id == null) {
		// list = dao.getListByRegion(params, region_id, pageSize, pageNumber,
		// orderBy);
		// count = dao.countByRegion(params, region_id);
		// } else if (region_id == null && speciality_id != null) {
		// list = dao.getListBySpeciality(params, speciality_id, pageSize,
		// pageNumber, orderBy);
		// count = dao.countBySpeciality(params, speciality_id);
		// specialityDesc = specDescDao.getBySpecialityId(speciality_id);
		// } else {
		// list = dao.getList(params, pageSize, pageNumber, orderBy);
		// count = dao.count(params);
		// }

		Results results = new Results();
		results.setCurrentPage(pageNumber);
		results.setResultList(doctors);
		results.setTotalFound(count);
		results.setMaxPage((int) Math.ceil((count / (double) pageSize)));
		if (specialityDesc != null) {
			results.setSpecialityDescription(specialityDesc.getDescriptionText());
		}
		return results;
	}

	@Override
	public List<Doctor> getAlike(Doctor doctor) {
		Map params = new HashMap<String, Object>();
		Long region_id = null;
		if (doctor.isKids()) {
			params.put("kids", true);
		}
		if (doctor.isHome()) {
			params.put("home", true);
		}
		params.put("not d.doctor_id", doctor.getDoctor_id());
		List<Long> specialityIds = specialityService.getByDoctorId(doctor.getDoctor_id());

		Long speciality_id = specialityIds.get(0);
		return (List<Doctor>) dao.getListBySpeciality(params, speciality_id, 2, 1, Constants.ORDER_BY_RATING);
	}

	@Override
	public List<Doctor> getListByClinicAndSpeciality(String clinic_id, String speciality_id) {
		Long speciality = null;
		Long clinic = null;
		if (clinic_id != null && speciality_id != null && speciality_id.matches("[0-9]+")
				&& clinic_id.matches("[0-9]+")) {
			speciality = Long.parseLong(speciality_id);
			clinic = Long.parseLong(clinic_id);
			return dao.getListByClinicAndSpeciality(clinic, speciality);
		} else if (clinic_id != null && clinic_id.matches("[0-9]+")) {
			clinic = Long.parseLong(clinic_id);
			return dao.getListByClinic(clinic);
		}
		return new ArrayList<Doctor>();
	}
	
	@Override
	public Map<String, Object> getListForClinic(String clinic, String speciality, String kids,
	        String home, int pageSize,
			int pageNumber, String state, String order, String doctorprofile_id) {
		Long speciality_id = null;
		Long clinic_id = null;
		Map params = new HashMap<String, Object>();
		
		if (!doctorprofile_id.equals(Constants.ALL)) {
			params.put(Constants.PARAM_DOCTOR_PROFILE_ID, Long.parseLong(doctorprofile_id));
		}
		
		if (!kids.equals(Constants.ALL)) {
			params.put(Constants.PARAM_KIDS, Boolean.parseBoolean(kids));
		}
		if (!home.equals(Constants.ALL)) {
			params.put(Constants.PARAM_HOME, Boolean.parseBoolean(home));
		}
		if (speciality.matches("[0-9]+")) {
			speciality_id = Long.parseLong(speciality);
			params.put(Constants.PARAM_SPECIALITY_ID, speciality_id);
		}
		if (clinic.matches("[0-9]+")) {
			clinic_id = Long.parseLong(clinic);
			params.put(Constants.PARAM_CLINIC_ID, clinic_id);
		}
		params.put(Constants.PARAM_PAGE_NUMBER, pageNumber);
		params.put(Constants.PARAM_PAGE_SIZE, Constants.PAGE_SIZE);
		params.put(Constants.PARAM_STATE, state);
		params.put(Constants.PARAM_ORDER_BY, order);
		Map<String, Object> results = new HashMap<>();
		long counter = dao.countByClinic(new HashMap<String, Object>(params));
		int maxPage = (int) Math.ceil((counter / (double) Constants.PAGE_SIZE));
		results.put("maxPage", maxPage);
		results.put("resultSet", dao.getListByClinic(params));
		results.put("currentPage", pageNumber);
		return results;
	}

	public List<DoctorName> getNamesByInput(String input) {
		return dao.getNamesByInput(input);

	}

	@Override
	public List<DoctorName> getNamesByInput(String input, Long clinicId) {
		return dao.getNamesByInput(input, clinicId);
	}

}
