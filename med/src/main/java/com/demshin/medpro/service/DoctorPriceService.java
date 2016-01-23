package com.demshin.medpro.service;

import java.util.Date;
import java.util.List;

import com.demshin.medpro.dto.DoctorSchedule;
import com.demshin.medpro.entities.DoctorPrice;

public interface DoctorPriceService {

	public List<DoctorPrice> getByClinicAndSpeciality(String clinic_id, String speciality_id);
	
	public List<DoctorSchedule> getByClinicSpecialitySchedule(String clinic_id, String doctor_id, String speciality_id, Date date);
}
