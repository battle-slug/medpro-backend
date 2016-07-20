package com.demshin.medpro.dao;

import java.util.List;

import com.demshin.medpro.entities.Appointment;

public interface AppointmentDao {

	public Appointment save(Appointment appointment);

	public List<Appointment> getByDoctorProfileIdMonthYear(Long doctorProfileId, int monthNumber, int year);

	public List<Appointment> getByFilter(Long clinicId);

	public Appointment get(Long id);
}
