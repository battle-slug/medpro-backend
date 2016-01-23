package com.demshin.medpro.service;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demshin.medpro.dao.PromoDao;
import com.demshin.medpro.dto.Results;
import com.demshin.medpro.entities.Promo;

@Service
@Transactional
public class PromoServiceImpl implements PromoService {

	@Autowired
	PromoDao dao;

	@Override
	public Results getByClinicAndSpecialityAndRegion(String clinic, String speciality, String region, int pageSize, int pageNumber) {
		Long speciality_id = null;
		Long region_id = null;
		Long clinic_id = null;
		Results results = new Results();
		long count =0L;
		List<Promo> promos = null;
		if (clinic.matches("[0-9]+")) {
			clinic_id = Long.parseLong(clinic);
		}
		if (speciality.matches("[0-9]+")) {
			speciality_id = Long.parseLong(speciality);
		}
		if (region.matches("[0-9]+")) {
			region_id = Long.parseLong(region);
		}
		if (clinic_id != null) {
			promos = dao.getByClinicAndSpeciality(clinic_id, speciality_id);
		} else {
			promos = dao.getBySpecialityAndRegion(speciality_id, region_id, pageSize, pageNumber);
			count = dao.countBySpecialityAndRegion(speciality_id, region_id);
		}
		

		results.setResultList(promos);
		results.setCurrentPage(pageNumber);
		results.setTotalFound(count);
		results.setMaxPage((int) Math.ceil((count / (double) pageSize)));
		return results;
	}

	@Override
	public Promo create(Promo promo) {
		return dao.create(promo);
	}

	@Override
	public Promo edit(Promo promo) {

		return dao.edit(promo);
	}

}
