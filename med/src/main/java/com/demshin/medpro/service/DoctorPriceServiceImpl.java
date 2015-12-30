package com.demshin.medpro.service;

import java.util.ArrayList;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demshin.medpro.dao.DoctorPriceDao;
import com.demshin.medpro.entities.DoctorPrice;

@Service
@Transactional
public class DoctorPriceServiceImpl implements DoctorPriceService {

	@Autowired
	DoctorPriceDao dao;

	@Override
	public List<DoctorPrice> getByClinicAndSpeciality(String clinic_id, String speciality_id) {
		if (speciality_id.matches("[0-9]+") && clinic_id.matches("[0-9]+")) {
			return dao.getByClinicAndSpeciality(Long.parseLong(clinic_id), Long.parseLong(speciality_id));
		} else if (clinic_id.matches("[0-9]+")) {
			return dao.getByClinicId(Long.parseLong(clinic_id));
		}
		return new ArrayList<DoctorPrice>();
	}

}
