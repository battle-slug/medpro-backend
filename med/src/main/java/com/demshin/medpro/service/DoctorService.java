package com.demshin.medpro.service;

import java.util.List;

import com.demshin.medpro.dto.Results;
import com.demshin.medpro.entities.Doctor;
import com.demshin.medpro.entities.DoctorName;

public interface DoctorService {
	Doctor create(final Doctor doctor);

	Doctor get(Long id);

	boolean delete(Long id);

	Doctor edit(Doctor doctor);

	Results getDoctorsByFilter(String speciality_id, String region_id, String kids, String home, int pageSize,
			int pageNumber, String order);
	
	List<Doctor> getListByClinicAndSpeciality(String clinic_id, String speciality_id);

	List<Doctor> getAlike(Doctor doctor);

	List<Doctor> getListForClinic(String clinic_id, String speciality_id, String kids, String home, int pageSize,
			int pageNumber, String state, String order, String doctorprofile_id);
	
	List<Doctor> getListByClinicAndSpeciality(Long clinic_id, Long speciality_id);
	
	List<DoctorName> getNamesByInput(String input);

	Doctor get(Long doctor_id, Long doctorprofile_id);

	List<DoctorName> getNamesByInput(String input, Long clinicId);
	
}
