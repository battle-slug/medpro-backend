package com.demshin.medpro.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.demshin.medpro.dao.SpecialityDao;
import com.demshin.medpro.entities.Speciality;
@Component
@Service
@Transactional
public class SpecialityServiceImpl implements SpecialityService {

	@Autowired
	private SpecialityDao dao;
	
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

}
