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

}
