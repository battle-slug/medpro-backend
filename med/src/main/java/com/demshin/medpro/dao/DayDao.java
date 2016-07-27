package com.demshin.medpro.dao;

import java.util.List;

import com.demshin.medpro.entities.DayEnriched;

public interface DayDao {
	/**
	 * Get all schedules for specific doctor_id (not doctorProfile_id!). Used to
	 * get all schedules across all the clinics to create new schedule for new
	 * doctorprofile to avoid time overlapping.
	 */
	List<DayEnriched> getAllDayByDoctorId(Long doctorId);
}
