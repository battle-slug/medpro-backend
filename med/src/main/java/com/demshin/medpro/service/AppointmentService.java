package com.demshin.medpro.service;

import java.util.List;

import com.demshin.medpro.dto.RestResponse;
import com.demshin.medpro.entities.Appointment;

public interface AppointmentService {
	public List<Appointment> getAllByDoctorProfileId(String doctorProfileId);

	public RestResponse create(Appointment appointment);

	public List<Appointment> getByDoctorProfileMonth(String doctorProfileId, int monthNumber, int year);
}
