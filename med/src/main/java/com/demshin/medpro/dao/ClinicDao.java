package com.demshin.medpro.dao;

import java.util.List;

import com.demshin.medpro.entities.Clinic;

public interface ClinicDao {
	
	public void saveClinic(Clinic clinic);

	public boolean deleteClinic(Clinic clinic);

	public Clinic editClinic(Clinic clinic);

	public Clinic findClinic(Long id);

	public List<Clinic> getAllClinics();
}
