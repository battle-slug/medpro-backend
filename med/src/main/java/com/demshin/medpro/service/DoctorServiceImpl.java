package com.demshin.medpro.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.demshin.medpro.dao.DoctorDao;
import com.demshin.medpro.entities.Doctor;

@Service
@Transactional
public class DoctorServiceImpl implements DoctorService {

	@Autowired
	DoctorDao dao;

	public DoctorServiceImpl() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public Doctor create(Doctor doctor) {
		dao.saveDoctor(doctor);
		return doctor;
	}

	@Override
	public List<Doctor> getAll() {
		return dao.getAllDoctors();
	}

	@Override
	public Doctor get(Long id) {
		return dao.findDoctor(id);
	}

	@Override
	public boolean delete(Long id) {
		Doctor tempDoc = dao.findDoctor(id);
		if (tempDoc != null) {
			dao.deleteDoctor(tempDoc);
			return true;
		}
		return false;
	}

	@Override
	public Doctor edit(Doctor doctor) {
		dao.editDoctor(doctor);
		return doctor;
	}

	@Override
	public List<Doctor> getDoctorsByDistrict(Long district_id) {
		// TODO Auto-generated method stub
		return null;
	}
	// TODO Refactor using generics
	@Override
	public List<Doctor> getDoctorsByFilter(Long region_id, Long speciality_id) {
		List<Doctor> doctors = null;
		if (region_id != null && speciality_id != null) {
			doctors = dao.getDoctorsByRegionAndSpeciality(region_id, speciality_id);
		} else if (region_id != null && speciality_id == null) {
			doctors = dao.getDoctorsByRegion(region_id);
		} else if (region_id == null && speciality_id != null) {
			doctors = dao.getDoctorsBySpeciality(speciality_id);
		}
		return doctors;
	}

}
