package com.demshin.medpro.dao;

import java.util.List;

import com.demshin.medpro.entities.DoctorProfile;
import com.demshin.medpro.entities.Option;

public interface DoctorProfileDao {
	DoctorProfile save(DoctorProfile doctorProfile);

	void delete(DoctorProfile doctorProfile);

	DoctorProfile findById(Long doctorProfile_id);

	DoctorProfile findByDoctorIdAndClinicId(Long clinicId, Long doctorId);

	List<Option> getAllNamesForClinic(Long clinicId);
}
