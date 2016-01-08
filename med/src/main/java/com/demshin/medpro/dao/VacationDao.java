package com.demshin.medpro.dao;

import java.util.List;

import com.demshin.medpro.entities.Vacation;

public interface VacationDao {
	public List<Vacation> getAllByDoctorAndClinic(Long doctor_id, Long clinic_id);

	public Vacation create(Vacation vacation);
}
