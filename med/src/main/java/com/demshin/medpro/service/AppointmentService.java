package com.demshin.medpro.service;

import java.util.List;

import com.demshin.medpro.entities.Appointment;
import com.demshin.medpro.exception.IllegalDataException;

public interface AppointmentService {


	public List<Appointment> getByDoctorProfileMonth(String doctorProfileId, int monthNumber, int year);

	public Appointment create(Appointment appointment) throws IllegalDataException;

	public List<Appointment> getByFilter(Long clinicId);

	public Appointment get(Long id);
}
