package com.demshin.medpro.service;

import com.demshin.medpro.entities.Schedule;

public interface ScheduleService {
public Schedule getByDoctorAndClinic(String clinic_id, String speciality_id);
}
