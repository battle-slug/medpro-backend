package com.demshin.medpro.service;

import java.util.List;

import com.demshin.medpro.dto.DoctorProfileDTO;
import com.demshin.medpro.entities.Doctor;
import com.demshin.medpro.entities.DoctorProfile;
import com.demshin.medpro.entities.Option;
import com.demshin.medpro.exception.IllegalDataException;

public interface DoctorProfileService {

	void delete(String doctorProfile_id, String currentClinicId);

    void saveWithSchedule(DoctorProfileDTO doctorProfileDTO) throws IllegalDataException;

    void saveWithSchedule(DoctorProfileDTO doctorProfileDTO, String currentClinicId) throws IllegalDataException;
	
	Doctor createWithSchedule(DoctorProfileDTO doctorProfileDTO, String currentClinicId) throws IllegalDataException;
	
	DoctorProfileDTO getDoctorProfileDetails(String doctorProfile_id);

	DoctorProfileDTO getDoctorProfileDetailsFull(String doctorProfileId);

	DoctorProfile get(Long doctorProfile_id);

	DoctorProfile save(DoctorProfile doctorProfile);

	DoctorProfile getByClinicIdDoctorId(Long clinicId, Long doctorId);

	List<Option> getAllNamesForClinic(Long clinicId);
}
