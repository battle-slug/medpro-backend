package com.demshin.medpro.service;

import java.util.List;

import com.demshin.medpro.dto.ClinicUserDTO;
import com.demshin.medpro.dto.Results;
import com.demshin.medpro.entities.Clinic;
import com.demshin.medpro.entities.ClinicSuperuser;
import com.demshin.medpro.exception.IllegalDataException;

public interface ClinicService {
	public Clinic create(final Clinic clinic) throws IllegalDataException;

	public Clinic get(Long id);

	public boolean delete(Long id);

	public Clinic edit(Clinic clinic);

	public Results getClinicsByFilter(String speciality_id, String region_id, String network, int pageNumber,
			String order);

	public List<Clinic> getAlike(Clinic clinic);

	public List<ClinicSuperuser> getListForSuperuser(Long clinicId, Long specialityId, String state,
	        String createdBy, boolean notActive, boolean editedProfile, boolean paidPackage,
	        String orderBy, int pageNumber, String beginning, String end);

	public ClinicUserDTO getClinicUser(Long clinic_id);

	Clinic saveClinicUser(ClinicUserDTO dto, String username) throws IllegalDataException;

}
