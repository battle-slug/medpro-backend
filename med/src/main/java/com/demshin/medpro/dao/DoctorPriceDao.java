package com.demshin.medpro.dao;

import java.util.List;

import com.demshin.medpro.entities.DoctorPrice;

public interface DoctorPriceDao {
	public List<DoctorPrice> getByClinicId(Long id);

	public List<DoctorPrice> getByClinicAndSpeciality(Long clinic_id, Long speciality_id);
}
