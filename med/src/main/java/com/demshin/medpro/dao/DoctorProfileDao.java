package com.demshin.medpro.dao;

import com.demshin.medpro.entities.DoctorProfile;

public interface DoctorProfileDao {
	DoctorProfile save(DoctorProfile doctorProfile);

	void delete(DoctorProfile doctorProfile);

	DoctorProfile findById(Long doctorProfile_id);

	DoctorProfile findByDoctorIdAndClinicId(Long clinicId, Long doctorId);
}
