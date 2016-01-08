package com.demshin.medpro.dao;

import java.util.List;

import com.demshin.medpro.entities.Schedule;

public interface ScheduleDao {
	public List<Schedule> getAllByDoctorAndClinic(Long doctor_id, Long clinic_id);

	public List<Schedule> getActiveByDoctorAndClinic(Long doctor_id, Long clinic_id);
	
	public Schedule create(Schedule schedule);
}
