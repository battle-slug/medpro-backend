package com.demshin.medpro.dao;

import java.util.List;

import com.demshin.medpro.entities.Doctor;

public interface DoctorDao {
	public void saveDoctor(Doctor doctor);

	public boolean deleteDoctor(Doctor doctor);

	public Doctor editDoctor(Doctor doctor);

	public Doctor findDoctor(Long id);

	public List<Doctor> getAllDoctors();
}
