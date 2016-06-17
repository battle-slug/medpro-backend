package com.demshin.medpro.service;

import java.util.List;
import java.util.Set;

import com.demshin.medpro.entities.Speciality;

public interface SpecialityService {
	public Speciality create(Speciality speciality);

	public List<Speciality> getAll();

	public Speciality get(Long id); 

	public boolean delete(Long id);

	public Speciality edit(Speciality speciality);
	
	public Set<Speciality> getByDoctorAndClinic(Long doctorProfile_id);
}
