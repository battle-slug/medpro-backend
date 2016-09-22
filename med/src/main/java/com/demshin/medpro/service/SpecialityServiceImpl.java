package com.demshin.medpro.service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.demshin.medpro.controller.ClinicAdminRestController;
import com.demshin.medpro.dao.DoctorProfileDao;
import com.demshin.medpro.dao.SpecialityDao;
import com.demshin.medpro.entities.DoctorProfile;
import com.demshin.medpro.entities.Speciality;

@Component
@Service
@Transactional
public class SpecialityServiceImpl implements SpecialityService {
	private static final Logger logger = LoggerFactory.getLogger(ClinicAdminRestController.class);
	@Autowired
	private SpecialityDao dao;

	@Autowired
	private DoctorProfileDao daoDoctorProfile;

	@Override
	public Speciality create(Speciality speciality) {
		dao.saveSpeciality(speciality);
		return speciality;
	}

	public SpecialityServiceImpl() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public List<Speciality> getAll() {
		return dao.getAllSpecialities();
	}

	@Override
	public Speciality get(Long id) {
		return dao.findSpeciality(id);
	}

	@Override
	public boolean delete(Long id) {
		Speciality tempSpec = dao.findSpeciality(id);
		if (tempSpec != null) {
			dao.deleteSpeciality(tempSpec);
			return true;
		}
		return false;
	}

	@Override
	public Speciality edit(Speciality speciality) {
		dao.editSpeciality(speciality);
		return speciality;
	}

	@Override
	public Set<Speciality> getByDoctorAndClinic(Long doctorProfile_id) {
		logger.info("Fetching specialities for doctor profile with doctorProfile_id {}", doctorProfile_id);
		Set<Speciality> result = new HashSet<Speciality>();
		if (doctorProfile_id == null) {
			logger.warn("doctorProfile_id is null, nothing to fetch");
			return result;
		}
		DoctorProfile dp = daoDoctorProfile.findById(doctorProfile_id);
		if (dp != null) {
			result = dp.getSpecialities();
		}
		return result;
	}

	@Override
	public List<Long> getByDoctorId(Long doctorId) {
		return dao.getByDoctorId(doctorId);
	}

}
