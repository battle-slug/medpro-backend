package com.demshin.medpro.service;

import java.util.List;

import com.demshin.medpro.entities.Doctor;

public interface DoctorService {
	public Doctor create(Doctor doctor);

	public List<Doctor> getAll();

	public Doctor get(Long id);

	public boolean delete(Long id);

	public Doctor edit(Doctor doctor); 
	
	public List<Doctor> getDoctorsByFilter(Long region_id, Long speciality_id);
	
	public List<Doctor> getDoctorsByDistrict(Long district_id);
}
