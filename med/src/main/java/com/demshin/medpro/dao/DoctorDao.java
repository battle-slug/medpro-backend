package com.demshin.medpro.dao;

import java.util.List;

import com.demshin.medpro.entities.Doctor;

public interface DoctorDao {
	public void saveDoctor(Doctor doctor);

	public boolean deleteDoctor(Doctor doctor);

	public Doctor editDoctor(Doctor doctor);

	public Doctor findDoctor(Long id);

	public List<Doctor> getAllDoctors(int pageSize, int pageNumber);

	public List<Doctor> getDoctorsByRegion(Long region_id, int pageSize, int pageNumber);

	public List<Doctor> getDoctorsBySpeciality(Long speciality_id);

	public List<Doctor> getDoctorsByRegionAndSpeciality(Long region_id, Long speciality_id, int pageSize, int pageNumber);
	
	
	
	public int getCount();
	
	public int getCountByRegion(Long region_id);

	public int getCountBySpeciality(Long speciality_id);

	public int getCountByRegionAndSpeciality(Long region_id, Long speciality_id);
}
