package com.demshin.medpro.service;

import java.util.List;
import java.util.Set;

import com.demshin.medpro.entities.Speciality;

public interface SpecialityService {
	Speciality create(Speciality speciality);

	List<Speciality> getAll();

	Speciality get(Long id);

	boolean delete(Long id);

	Speciality edit(Speciality speciality);

	Set<Speciality> getByDoctorAndClinic(Long doctorProfile_id);
	
	List<Long> getByDoctorId(Long doctorId);
}
