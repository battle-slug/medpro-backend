package com.demshin.medpro.service;

import java.util.List;
import java.util.Map;

import org.springframework.security.core.userdetails.UserDetails;

import com.demshin.medpro.dto.ClinicUserDTO;
import com.demshin.medpro.dto.Results;
import com.demshin.medpro.entities.Clinic;
import com.demshin.medpro.exception.IllegalDataException;

public interface ClinicService {
	public Clinic create(final Clinic clinic) throws IllegalDataException;

	public Clinic get(Long id);

	public boolean delete(Long id);

	public Clinic edit(Clinic clinic);

	public Results getClinicsByFilter(String speciality_id, String region_id, String network, int pageNumber,
			String order);

	public List<Clinic> getAlike(Clinic clinic);

	public Map<String, Object> getListForSuperuser(Long clinicId, Long specialityId, String state,
	        String createdBy, String notActive, String editedProfile, String paidPackage,
	        String orderBy, int pageNumber, String beginning, String end);

	public ClinicUserDTO getClinicUser(Long clinic_id);

	Clinic saveClinicUser(ClinicUserDTO dto, UserDetails userDetails, boolean isAdmin) throws IllegalDataException;

}
