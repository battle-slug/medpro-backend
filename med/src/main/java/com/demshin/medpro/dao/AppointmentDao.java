package com.demshin.medpro.dao;

import java.util.List;
import java.util.Map;

import com.demshin.medpro.entities.Appointment;
import com.demshin.medpro.entities.AppointmentShort;

public interface AppointmentDao {

	public Appointment save(Appointment appointment);

	public List<Appointment> getByDoctorProfileIdMonthYear(Long doctorProfileId, int monthNumber,
	        int year);

	public List<Appointment> getByFilter(Long clinicId);

	public Appointment get(Long id);

	public List<AppointmentShort> getByFilter(Map params);

	public int getCountByFilter(Map params);

	public long getClinicIdForAppointment(Long id);
}
