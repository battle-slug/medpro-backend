package com.demshin.medpro.service;

import java.util.Map;

import com.demshin.medpro.entities.Doctor;
import com.demshin.medpro.entities.Results;

public interface DoctorService {
	public Doctor create(final Doctor doctor);

	public Doctor get(Long id);

	public boolean delete(Long id);

	public Doctor edit(Doctor doctor); 
	
	public Results getDoctorsByFilter(Map params, Long speciality_id, Long region_id, int pageNumber, String orderBy);
}
