package com.demshin.medpro.dao;

import java.util.List;

import com.demshin.medpro.entities.Speciality;

public interface SpecialityDao {
	public void saveSpeciality(Speciality speciality);

	public boolean deleteSpeciality(Speciality speciality);

	public Speciality editSpeciality(Speciality speciality);

	public Speciality findSpeciality(Long id);

	public List<Speciality> getAllSpecialities();

}
