package com.demshin.medpro.dao;

import java.util.List;

import com.demshin.medpro.entities.Doctor;

public interface DoctorDao {
	public void saveDoctor(Doctor doctor);

	public boolean deleteDoctor(Doctor doctor);

	public Doctor editDoctor(Doctor doctor);

	public Doctor findDoctor(Long id);

	public List<Doctor> getAllDoctors();

	public List<Doctor> getDoctorsByRegion(Long region_id);

	public List<Doctor> getDoctorsBySpeciality(Long speciality_id);

	public List<Doctor> getDoctorsByRegionAndSpeciality(Long region_id, Long speciality_id);

	public List<Doctor> getDoctorsByDistricts(Long district_id);
}
