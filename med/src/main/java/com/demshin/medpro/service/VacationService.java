package com.demshin.medpro.service;

import java.util.Date;
import java.util.List;

import com.demshin.medpro.entities.Vacation;

public interface VacationService {
	public List<Vacation> getAllByDoctorAndClinic(String doctor_id, String clinic_id);

	public List<Vacation> getAllByDoctorAndClinic(String doctor_id, String clinic_id, Date startingDay, Date endingDay);
	
	public Vacation create(Vacation vacation);
}
