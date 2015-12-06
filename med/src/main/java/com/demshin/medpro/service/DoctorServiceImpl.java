package com.demshin.medpro.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.demshin.medpro.dao.DoctorDao;
import com.demshin.medpro.dao.SpecialityDescriptionDao;
import com.demshin.medpro.entities.Doctor;
import com.demshin.medpro.entities.Results;
import com.demshin.medpro.entities.SpecialityDescription;
import com.demshin.medpro.util.Constants;

@Service
@Transactional
public class DoctorServiceImpl implements DoctorService {

	@Autowired
	DoctorDao dao;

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
		return (Doctor) dao.find(id);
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
	public Results getDoctorsByFilter(String speciality, String region, String kids, String home, int pageNumber,
			String order) {
		Map params = new HashMap<String, Object>();
		Long speciality_id = null;
		Long region_id = null;
		if (kids.equals(Constants.TRUE)) {
			params.put("kids", Boolean.parseBoolean(kids));
		}
		if (home.equals(Constants.TRUE)) {
			params.put("home", Boolean.parseBoolean(home));
		}
		if (speciality.matches("[0-9]+")) {
			speciality_id = Long.parseLong(speciality);
		}
		if (region.matches("[0-9]+")) {
			region_id = Long.parseLong(region);
		}
		List<Doctor> list = null;
		int pageSize = Constants.PAGE_SIZE;
		long count = 0L;
		String orderBy = "";
		SpecialityDescription specialityDesc = null;
		if (order.equals("price")) {
			orderBy = Constants.ORDER_BY_PRICE;
		} else if (order.equals("reviews")) {
			orderBy = Constants.ORDER_BY_REVIEWS;
		} else if (order.equals("rating")) {
			orderBy = Constants.ORDER_BY_RATING;
		}
		if (region_id != null && speciality_id != null) {
			list = (List<Doctor>) dao.getListBySpecialityAndRegion(params, speciality_id, region_id, pageSize,
					pageNumber, orderBy);
			count = dao.countBySpecialityAndRegion(params, speciality_id, region_id);
			specialityDesc = specDescDao.getBySpecialityId(speciality_id);
		} else if (region_id != null && speciality_id == null) {
			list = dao.getListByRegion(params, region_id, pageSize, pageNumber, orderBy);
			count = dao.countByRegion(params, region_id);
		} else if (region_id == null && speciality_id != null) {
			list = dao.getListBySpeciality(params, speciality_id, pageSize, pageNumber, orderBy);
			count = dao.countBySpeciality(params, speciality_id);
			specialityDesc = specDescDao.getBySpecialityId(speciality_id);
		} else {
			list = dao.getList(params, pageSize, pageNumber, orderBy);
			count = dao.count(params);
		}

		Results results = new Results();
		results.setCurrentPage(pageNumber);
		results.setResultList(list);
		results.setTotalFound(count);
		results.setMaxPage((int) Math.ceil((count / (double) pageSize)));
		if (specialityDesc != null) {
			results.setSpecialityDescription(specialityDesc.getDescriptionText());
		}
		return results;
	}

}
