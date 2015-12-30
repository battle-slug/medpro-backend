package com.demshin.medpro.dao;

import java.util.List;

import com.demshin.medpro.entities.Doctor;

public interface DoctorDao extends GenericDao {
	public List<Doctor> getListByClinicAndSpeciality(Long clinic_id, Long speciality_id);

	public List<Doctor> getListByClinic(Long clinic);
}
