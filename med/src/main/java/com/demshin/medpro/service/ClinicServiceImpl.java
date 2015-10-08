package com.demshin.medpro.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.demshin.medpro.dao.ClinicDao;
import com.demshin.medpro.entities.Clinic;

@Service
@Transactional
public class ClinicServiceImpl implements ClinicService {

	@Autowired
	ClinicDao dao;

	public ClinicServiceImpl() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public void create(Clinic clinic) {
		dao.saveClinic(clinic);
	}

	@Override
	public List<Clinic> getAll() {
		return dao.getAllClinics();
	}

	@Override
	public Clinic get(Long id) {
		return dao.findClinic(id);
	}

	@Override
	public boolean delete(Long id) {
		Clinic tempClin = dao.findClinic(id);
		if (tempClin != null) {
			dao.deleteClinic(tempClin);
			return true;
		}
		return false;
	}

	@Override
	public void edit(Clinic clinic) {
		dao.editClinic(clinic);
	}
// TODO Refactor using generics
	@Override 
	public List<Clinic> getClinicsByFilter(Long region_id, Long speciality_id) {
		List<Clinic> clinics = null;
		if (region_id != null && speciality_id != null) {
			clinics = dao.getClinicsByRegionAndSpeciality(region_id, speciality_id);
		} else if (region_id != null && speciality_id == null) {
			clinics = dao.getClinicsByRegion(region_id);
		} else if (region_id == null && speciality_id != null) {
			clinics = dao.getClinicsBySpeciality(speciality_id);
		}
		return clinics;
	}

}
