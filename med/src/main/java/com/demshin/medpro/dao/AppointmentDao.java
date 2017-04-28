package com.demshin.medpro.dao;

import java.util.List;
import java.util.Map;

import com.demshin.medpro.entities.Appointment;
import com.demshin.medpro.entities.AppointmentShort;

public interface AppointmentDao {

	Appointment save(Appointment appointment);

	List<Appointment> getByDoctorProfileIdMonthYear(Long doctorProfileId, int monthNumber,
	        int year);

	List<Appointment> getByFilter(Long clinicId);

	Appointment get(Long id);

	List<AppointmentShort> getByFilter(Map<String, Object> params);

	int getCountByFilter(Map<String, Object> params);

	long getClinicIdForAppointment(Long id);
}
