package com.demshin.medpro.dao;

import java.util.List;
import java.util.Map;

import com.demshin.medpro.entities.Doctor;
import com.demshin.medpro.entities.DoctorName;

public interface DoctorDao extends GenericDao {
	List<Doctor> getListByClinicAndSpeciality(Long clinic_id, Long speciality_id);
	
	List<Doctor> getListBySpecialityRegion(Map<String, Object> params);

	List<Doctor> getListByClinic(Long clinic);

	List<Doctor> getListByClinic(Map<String, Object> params);

	List<DoctorName> getNamesByInput(String input);
	
	long countBySpecialityAndRegion(Map<String, Object> params);

	Doctor find(Long doctor_id, Long doctorprofile_id);

	List<DoctorName> getNamesByInput(String input, Long clinicId);

	long countByClinic(Map<String, Object> params);
}
