package com.demshin.medpro.dao;

import java.util.List;
import java.util.Map;

import com.demshin.medpro.entities.Doctor;

public interface DoctorDao extends GenericDao {
	public List<Doctor> getListByClinicAndSpeciality(Long clinic_id, Long speciality_id);

	public List<Doctor> getListByClinic(Long clinic);
	
	public List<Doctor> getListBySpecialityRegionClinic(Map params, Long speciality_id, Long region_id, Integer pageSize,
			Integer pageNumber, String orderBy);
}
