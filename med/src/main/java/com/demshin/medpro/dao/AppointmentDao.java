package com.demshin.medpro.dao;

import java.util.List;

import com.demshin.medpro.entities.Appointment;

public interface AppointmentDao {
	public List<Appointment> getAllByDoctorAndClinic(Long doctor_id, Long clinic_id);

	public Appointment create(Appointment appointment);

	public List<Appointment> getByDoctorClinicMonth(Long doctor_id, Long clinic_id, int month);
}
