package com.demshin.medpro.service;

import java.util.List;

import com.demshin.medpro.dto.Results;
import com.demshin.medpro.entities.Doctor;

public interface DoctorService {
	public Doctor create(final Doctor doctor);

	public Doctor get(Long id);

	public boolean delete(Long id);

	public Doctor edit(Doctor doctor);

	public Results getDoctorsByFilter(String speciality_id, String region_id, String kids, String home, int pageSize,
			int pageNumber, String order);

	public List<Doctor> getAlike(Doctor doctor);

	public List<Doctor> getListByClinicAndSpeciality(String clinic_id, String speciality_id);
}
