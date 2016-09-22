package com.demshin.medpro.dao;

import java.util.List;

import com.demshin.medpro.entities.Speciality;

public interface SpecialityDao {
	void saveSpeciality(Speciality speciality);

	boolean deleteSpeciality(Speciality speciality);

	Speciality editSpeciality(Speciality speciality);

	Speciality findSpeciality(Long id);

	List<Speciality> getAllSpecialities();

	List<Long> getByDoctorId(Long doctorId);

}
