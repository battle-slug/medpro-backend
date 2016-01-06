package com.demshin.medpro.service;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demshin.medpro.dao.ClinicSimilarDao;
import com.demshin.medpro.entities.Clinic;
import com.demshin.medpro.entities.ClinicSimilar;

@Service
@Transactional
public class ClinicSimilarServiceImpl implements ClinicSimilarService {

	@Autowired
	ClinicSimilarDao dao;

	@Override
	public List<ClinicSimilar> getAlike(Clinic clinic) {
		return dao.getAlike(clinic);
	}

}
