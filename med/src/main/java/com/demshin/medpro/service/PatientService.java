package com.demshin.medpro.service;

import java.util.List;

import com.demshin.medpro.entities.Option;
import com.demshin.medpro.entities.Patient;

public interface PatientService {
	List<Patient> getByName(String input);

	List<Patient> getPatientsByPhone(String input);

	List<Option> getPatientPhones(String input);

	List<Option> getPatientNames(String input);
}
