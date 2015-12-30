package com.demshin.medpro.service;

import java.util.List;

import com.demshin.medpro.entities.DoctorPrice;

public interface DoctorPriceService {

	public List<DoctorPrice> getByClinicAndSpeciality(String clinic_id, String speciality_id);
}
