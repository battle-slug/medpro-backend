package com.demshin.medpro.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demshin.medpro.dao.VacationDao;
import com.demshin.medpro.entities.Vacation;

@Service
@Transactional
public class VacationServiceImpl implements VacationService {
	@Autowired
	VacationDao dao;

	@Override
	public Vacation create(Vacation vacation) {
		// TODO Auto-generated method stub
		return dao.create(vacation);
	}

	@Override
	public List<Vacation> getAllByDoctorProfileId(String doctorProfileId) {
		return dao.getAllByDoctorProfileId(Long.parseLong(doctorProfileId));
	}

	@Override
	public List<Vacation> getAllByDoctorProfileId(String doctorProfileId, Date startingDay, Date endingDay) {
		return dao.getAllByDoctorProfileIdAndDates(Long.parseLong(doctorProfileId), startingDay, endingDay);
	}

}
