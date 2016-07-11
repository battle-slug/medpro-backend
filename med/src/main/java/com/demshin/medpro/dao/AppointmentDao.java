package com.demshin.medpro.dao;

import java.util.List;

import com.demshin.medpro.entities.Appointment;

public interface AppointmentDao {
	public List<Appointment> getAllByDoctorProfileId(Long doctor_id);

	public Appointment create(Appointment appointment);

	public List<Appointment> getByDoctorProfileIdMonthYear(Long doctorProfileId, int monthNumber, int year);
}
