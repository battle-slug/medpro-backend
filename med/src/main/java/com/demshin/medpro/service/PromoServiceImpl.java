package com.demshin.medpro.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demshin.medpro.dao.PromoDao;
import com.demshin.medpro.dto.Results;
import com.demshin.medpro.entities.Clinic;
import com.demshin.medpro.entities.Promo;
import com.demshin.medpro.exception.IllegalDataException;
import com.demshin.medpro.util.Constants;

@Service
@Transactional
public class PromoServiceImpl implements PromoService {

	private static final Logger logger = LoggerFactory.getLogger(PromoServiceImpl.class);

	@Autowired
	PromoDao dao;

	@Autowired
	ClinicService clinicService;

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
	public Map<String, Object> getByFilter(Long specialityId, String beginning, String end,
	        String state, String orderBy, Integer pageNumber) {
		Map<String, Object> results = new HashMap<>();
		List<Promo> promos = dao.getByFilter(specialityId, beginning, end, state, orderBy,
		        pageNumber, Constants.PAGE_SIZE);

		long counter = dao.countByFilter(specialityId, beginning, end, state);

		int maxPage = (int) Math.ceil((counter / (double) Constants.PAGE_SIZE));
		results.put("maxPage", maxPage);
		results.put("resultSet", promos);
		results.put("currentPage", pageNumber);
		return results;
	}

	@Override
	public Promo create(Promo promo, Long clinicId) throws IllegalDataException {
		if (promo == null || clinicId == null) {
			logger.info("Discount {} or clinicId is null, nothing to create.", promo, clinicId);
			throw new IllegalDataException("Wrong discount object");
		}
		if (promo.getId() != null) {
			logger.info("Discount with id {} already exists.", promo.getId());
			throw new IllegalDataException("Discount already exists");
		}
		Clinic clinic = clinicService.get(clinicId);
		promo.setClinic(clinic);
		return dao.create(promo);
	}

	@Override
	public Promo save(Promo promo, Long clinicId) throws IllegalDataException {
		if (promo == null || clinicId == null) {
			logger.info("Discount {} or clinicId is null, nothing to save.", promo, clinicId);
			throw new IllegalDataException("Wrong discount object");
		}
		if (promo.getId() == null) {
			logger.info("New discount, wrong method.", promo.getId());
			throw new IllegalDataException("Discount already exists");
		}
		Promo oldPromo = dao.get(promo.getId());
		if (oldPromo == null) {
			logger.info("Discount with id {} doesn't exist.", promo.getId());
			throw new IllegalDataException("Discount doesn't exist.");
		}
		if (oldPromo.getClinic_id() != clinicId) {
			logger.info("Discount with id {} cannot be changed by clinic with id {} ",
			        promo.getId(), clinicId);
			throw new IllegalDataException("Discount doesn't exist.");
		}
		return dao.edit(promo);
	}

	@Override
	public Promo get(long id) {
		return dao.get(id);
	}

}
