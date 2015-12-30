package com.demshin.medpro.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.demshin.medpro.dao.DoctorSimilarDao;
import com.demshin.medpro.entities.Doctor;
import com.demshin.medpro.entities.DoctorSimilar;

@Service
@Transactional
public class DoctorSimilarServiceImpl implements DoctorSimilarService {

	@Autowired
	DoctorSimilarDao dao;

	@Override
	public List<DoctorSimilar> getAlike(Doctor doctor) {
		return dao.getAlike(doctor);
	}
}
