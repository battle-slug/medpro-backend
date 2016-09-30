package com.demshin.medpro.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demshin.medpro.dao.PatientDao;
import com.demshin.medpro.dto.Option;
import com.demshin.medpro.entities.Patient;

@Service
@Transactional
public class PatientServiceImpl implements PatientService {
	// private static final Logger logger =
	// LoggerFactory.getLogger(PatientServiceImpl.class);
	@Autowired
	private PatientDao dao;

	@Override
	public List<Patient> getByName(String input) {
		// TODO Auto-generated method stub
		return dao.getByName(input.toLowerCase());
	}

	@Override
	public List<Patient> getPatientsByPhone(String input) {
		// TODO Auto-generated method stub
		return dao.getPatientsByPhone(input);
	}

	@Override
	public List<Option> getPatientPhones(String input) {
		List<Patient> patients = dao.getPatientsByPhone(input);
		List<Option> options = new ArrayList<>();
		Set<String> phones = new HashSet<>();
		for (Patient patient : patients) {
			if (!phones.contains(patient.getPhone())) {
				options.add(new Option(patient.getPhone(), patient.getPhone()));
				phones.add(patient.getPhone());
			}
		}
		return options;
	}

	@Override
	public List<Option> getPatientNames(String input) {
		List<Patient> patients = dao.getByName(input);
		List<Option> options = new ArrayList<>();
		Set<String> names = new HashSet<>();
		for (Patient patient : patients) {
			if (!names.contains(patient.getName())) {
				options.add(new Option(patient.getId().toString(), patient.getName()));
				names.add(patient.getName());
			}
		}
		return options;
	}

}
