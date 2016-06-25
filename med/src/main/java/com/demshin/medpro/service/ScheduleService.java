package com.demshin.medpro.service;

import java.util.List;

import com.demshin.medpro.dto.ScheduleVacationsDTO;
import com.demshin.medpro.entities.Day;
import com.demshin.medpro.entities.Schedule;

public interface ScheduleService {
	List<Schedule> getAllByDoctorAndClinic(String doctor_id, String clinic_id);

	Schedule save(Schedule schedule);

	List<Day> getMonthSchedule(String doctor_id, String clinic_id, int month, int year);

	List<Day> getAllDoctorIntervals(String doctor_id);

	List<Day> getMonthSchedule(ScheduleVacationsDTO dto, int monthNumber, int year);

}
