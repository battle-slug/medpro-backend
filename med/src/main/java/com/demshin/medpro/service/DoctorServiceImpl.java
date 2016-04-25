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
			specialityDesc = specDescDao.getBySpecialityId(speciality_id);
		}
		if (region.matches("[0-9]+")) {
			region_id = Long.parseLong(region);
		}
		List<Doctor> doctors = dao.getListBySpecialityAndRegion(params, speciality_id, region_id, pageSize, pageNumber,
				order);
		long count = 0L;
		count = dao.countBySpecialityAndRegion(params, speciality_id, region_id);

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
		Long speciality_id = doctor.getSpecialities().iterator().next().getSpeciality_id();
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
	public List<Doctor> getListByClinicAndSpeciality(Long clinic_id, Long speciality_id) {
		if (clinic_id != null && speciality_id != null) {
			return getListByClinicAndSpeciality(clinic_id.toString(), speciality_id.toString());
		} else if (clinic_id != null) {
			return getListByClinicAndSpeciality(clinic_id.toString(), null);
		}
		return new ArrayList<Doctor>();
	}

}
