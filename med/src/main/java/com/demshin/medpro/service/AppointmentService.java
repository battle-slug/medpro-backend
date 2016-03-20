package com.demshin.medpro.service;

import java.util.List;

import com.demshin.medpro.dto.RestResponse;
import com.demshin.medpro.entities.Appointment;

public interface AppointmentService {
	public List<Appointment> getAllByDoctorAndClinic(String doctor_id, String clinic_id);

	public RestResponse create(Appointment appointment);

	public List<Appointment> getByDoctorClinicMonth(String doctor_id, String clinic_id, int monthNumber, int year);
}
