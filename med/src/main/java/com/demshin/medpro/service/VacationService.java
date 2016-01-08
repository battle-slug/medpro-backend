package com.demshin.medpro.service;

import java.util.List;

import com.demshin.medpro.entities.Vacation;

public interface VacationService {
	public List<Vacation> getAllByDoctorAndClinic(String doctor_id, String clinic_id);

	public Vacation create(Vacation vacation);
}
