package com.demshin.medpro.service;

import java.util.ArrayList;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demshin.medpro.dao.AppointmentDao;
import com.demshin.medpro.entities.Appointment;

@Service
@Transactional
public class AppointmentServiceImpl implements AppointmentService {

	@Autowired
	AppointmentDao dao;

	@Override
	public List<Appointment> getAllByDoctorAndClinic(String doctor_id, String clinic_id) {
		if (clinic_id.matches("[0-9]+") && doctor_id.matches("[0-9]+")) {
			Long clinic = Long.parseLong(clinic_id);
			Long doctor = Long.parseLong(doctor_id);
			return dao.getAllByDoctorAndClinic(doctor, clinic);
		}
		return new ArrayList<Appointment>();
	}

	@Override
	public Appointment create(Appointment appointment) {
		// TODO Auto-generated method stub
		return dao.create(appointment);
	}

	@Override
	public List<Appointment> getByDoctorClinicMonth(String doctor_id, String clinic_id, int monthNumber, int year) {
		if (clinic_id.matches("[0-9]+") && doctor_id.matches("[0-9]+")) {
			Long clinic = Long.parseLong(clinic_id);
			Long doctor = Long.parseLong(doctor_id);
			return dao.getByDoctorClinicMonthYear(doctor, clinic, monthNumber, year);
		}
		return new ArrayList<Appointment>();
	}

}
