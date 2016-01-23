package com.demshin.medpro.service;

import java.util.List;

import com.demshin.medpro.entities.Day;
import com.demshin.medpro.entities.Schedule;

public interface ScheduleService {
	public List<Schedule> getAllByDoctorAndClinic(String doctor_id, String clinic_id);

	public Schedule create(Schedule schedule);

	public List<Day> getMonthSchedule(String doctor_id, String clinic_id, int month, int year);
	
}
