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
	public List<Vacation> getAllByDoctorAndClinic(String doctor_id, String clinic_id) {
//		if (clinic_id.matches("[0-9]+") && doctor_id.matches("[0-9]+")) {
//			Long clinic = Long.parseLong(clinic_id);
//			Long doctor = Long.parseLong(doctor_id);
//			return dao.getAllByDoctorAndClinic(doctor, clinic);
//		}
		return new ArrayList<Vacation>();
	}

	@Override
	public Vacation create(Vacation vacation) {
		// TODO Auto-generated method stub
		return dao.create(vacation);
	}

	@Override
	public List<Vacation> getAllByDoctorAndClinic(String doctor_id, String clinic_id, Date startingDay,
			Date endingDay) {
		if (clinic_id.matches("[0-9]+") && doctor_id.matches("[0-9]+")) {
			Long clinic = Long.parseLong(clinic_id);
			Long doctor = Long.parseLong(doctor_id);
			return dao.getAllByDoctorAndClinic(doctor, clinic, startingDay, endingDay);
		}
		return null;
	}

}
