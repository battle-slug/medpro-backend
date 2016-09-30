package com.demshin.medpro.dao;

import java.util.List;

import com.demshin.medpro.entities.Patient;

public interface PatientDao {
	List<Patient> getByName(String name);

	List<Patient> getPatientsByPhone(String phone);
}
