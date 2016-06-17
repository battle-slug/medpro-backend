package com.demshin.medpro.dao;

import com.demshin.medpro.entities.DoctorProfile;
import com.demshin.medpro.exception.IllegalDataException;

public interface DoctorProfileDao {
	DoctorProfile save(DoctorProfile doctorProfile);

	void delete(DoctorProfile doctorProfile);

	DoctorProfile findById(Long doctorProfile_id);

	DoctorProfile findByDoctorIdAndClinicId(Long doctor_id, Long clinic_id) throws IllegalDataException;
}
