package com.demshin.medpro.service;

import java.util.List;

import com.demshin.medpro.dto.ScheduleVacationsDTO;
import com.demshin.medpro.entities.Day;
import com.demshin.medpro.entities.Schedule;

public interface ScheduleService {

	Schedule save(Schedule schedule);

	List<Day> getMonthSchedule(String doctorProfile_id, int month, int year, Long currentAppointmentId);

	List<Day> getAllDoctorIntervals(String doctor_id);

	List<Day> getMonthSchedule(ScheduleVacationsDTO dto, int monthNumber, int year);

	List<Schedule> getAllByDoctorProfileId(String doctorProfileId);

	List<Day> getMonthScheduleClinicIdDoctorId(Long clinicId, Long doctorId,
	        Integer monthNumber, Integer yearNumber);

}
