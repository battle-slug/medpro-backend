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
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<Clinic> getAll() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Clinic get(Long id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean delete(Long id) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void edit(Clinic clinic) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<Clinic> getClinicsByFilter(Long region_id, Long speciality_id) {
		// TODO Auto-generated method stub
		return null;
	}

}
