package com.demshin.medpro.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.demshin.medpro.dao.ClinicDao;
import com.demshin.medpro.dao.SpecialityDescriptionDao;
import com.demshin.medpro.dto.ClinicUserDTO;
import com.demshin.medpro.dto.Results;
import com.demshin.medpro.entities.Clinic;
import com.demshin.medpro.entities.SpecialityDescription;
import com.demshin.medpro.entities.User;
import com.demshin.medpro.exception.IllegalDataException;
import com.demshin.medpro.util.Constants;
import com.demshin.medpro.validators.ClinicValidationService;

@Service
@Transactional
public class ClinicServiceImpl implements ClinicService {

	private static final Logger logger = LoggerFactory.getLogger(ClinicServiceImpl.class);

	@Autowired
	ClinicValidationService validationService;

	@Autowired
	ClinicDao dao;

	@Autowired
	SpecialityDescriptionDao specDescDao;

	@Autowired
	UserService userService;

	@Override
	public Clinic create(Clinic clinic) throws IllegalDataException {
		logger.info("Creating new clinic");
		List<String> errors = validationService.validateCommercialName(clinic.getCommercial_name());
		errors.addAll(validationService.validateEmail(clinic.getEmail()));
		errors.addAll(validationService.validatePhone(clinic.getPhone()));
		if (!errors.isEmpty()) {
			logger.warn("Found errors during clinic validation: {}", errors.toArray());
			IllegalDataException e = new IllegalDataException();
			e.setCauses(errors);
			throw e;
		}
		dao.create(clinic);
		logger.info("Created new clinic with id {}", clinic.getClinic_id());
		return clinic;
	}

	@Override
	public Clinic get(Long id) {
		logger.info("Fetching clinic with id {}", id);
		return (Clinic) dao.find(id);
	}

	@Override
	public boolean delete(Long id) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Clinic edit(Clinic clinic) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Results getClinicsByFilter(String speciality, String region, String network, int pageNumber, String order) {
		Map params = new HashMap<String, Object>();
		Long speciality_id = null;
		Long region_id = null;
		if (!network.equals(Constants.ALL)) {
			params.put("network", Boolean.parseBoolean(network));
		}
		if (speciality.matches("[0-9]+")) {
			speciality_id = Long.parseLong(speciality);
		}
		if (region.matches("[0-9]+")) {
			region_id = Long.parseLong(region);
		}
		List<Clinic> list = null;
		int pageSize = Constants.PAGE_SIZE;
		long count = 0L;
		String orderBy = "";
		SpecialityDescription specialityDesc = null;
		if (order.equals("reviewsNumber")) {
			orderBy = Constants.ORDER_BY_REVIEWS;
		} else if (order.equals("rating")) {
			orderBy = Constants.ORDER_BY_RATING;
		}
		if (region_id != null && speciality_id != null) {
			list = (List<Clinic>) dao.getListBySpecialityAndRegion(params, speciality_id, region_id, pageSize,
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

	@Override
	public List<Clinic> getAlike(Clinic clinic) {
		Map params = new HashMap<String, Object>();

		if (clinic.isNetwork()) {
			params.put("network", true);
		}

		params.put("not d.clinic_id", clinic.getClinic_id());
		Long speciality_id = clinic.getSpecialities().iterator().next().getSpeciality_id();
		Long region_id = clinic.getRegions().getRegion_id();
		return (List<Clinic>) dao.getListBySpecialityAndRegion(params, speciality_id, region_id, 2, 1,
				Constants.ORDER_BY_RATING);
	}

	@Override
	public ClinicUserDTO getClinicUser(Long clinic_id) {
		ClinicUserDTO clinicUser = new ClinicUserDTO();
		logger.info("Fetching user for clinic_id {}", clinic_id);
		User user = userService.findByClinicId(clinic_id);
		logger.info("Fetching clinic for clinic_id {}", clinic_id);
		Clinic clinic = (Clinic) dao.find(clinic_id);
		User tempUser = new User();
		tempUser.setEmail(user.getEmail());
		tempUser.setUser_id(user.getUser_id());
		clinicUser.setClinic(clinic);
		clinicUser.setUser(tempUser);
		logger.info("Returning ClinicUserDTO for clinic_id {}", clinic_id);
		return clinicUser;
	}

}
