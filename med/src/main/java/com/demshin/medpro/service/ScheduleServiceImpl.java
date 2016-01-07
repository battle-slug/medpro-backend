package com.demshin.medpro.service;

import java.util.ArrayList;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demshin.medpro.dao.ScheduleDao;
import com.demshin.medpro.entities.Schedule;

@Service
@Transactional
public class ScheduleServiceImpl implements ScheduleService {
	@Autowired
	ScheduleDao dao;

	@Override
	public List<Schedule> getAllByDoctorAndClinic(String doctor_id, String clinic_id) {
		if (clinic_id.matches("[0-9]+") && doctor_id.matches("[0-9]+")) {
			Long clinic = Long.parseLong(clinic_id);
			Long doctor = Long.parseLong(doctor_id);
			return dao.getAllByDoctorAndClinic(doctor, clinic);
		}
		return new ArrayList<Schedule>();
	}

}
