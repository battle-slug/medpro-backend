package com.demshin.medpro.dao;

import java.util.List;

import com.demshin.medpro.entities.Interval;
import com.demshin.medpro.entities.Schedule;

public interface ScheduleDao {
	List<Schedule> getAllByDoctorAndClinic(Long doctor_id, Long clinic_id);

	List<Schedule> getActiveByDoctorAndClinic(Long doctor_id, Long clinic_id);
	
	Schedule save(Schedule schedule);

	List<Schedule> getAllDoctorSchedules(Long doctor_id);

	Schedule update(Schedule schedule);
}
