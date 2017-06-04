package com.demshin.medpro.service;

import java.util.List;
import java.util.Map;

import com.demshin.medpro.entities.ClinicSearchResultShort;
import org.springframework.security.core.userdetails.UserDetails;

import com.demshin.medpro.dto.ClinicShortDTO;
import com.demshin.medpro.dto.ClinicUserDTO;
import com.demshin.medpro.dto.Results;
import com.demshin.medpro.entities.Clinic;
import com.demshin.medpro.entities.Option;
import com.demshin.medpro.exception.IllegalDataException;

public interface ClinicService {
	public Clinic create(final Clinic clinic) throws IllegalDataException;

	public Clinic get(Long id);

	/**
	 * Returns ClinicDTO for showing details to user. Includes only fields
	 * needed for showing + reviews list.
	 */
	public ClinicShortDTO getIncomplete(Long id);

	public void delete(Long id, Long changedById) throws IllegalDataException;

	public Clinic edit(Clinic clinic);

	public Results getClinicsByFilter(String speciality_id, String region_id, String network, int pageNumber,
			String order);

	public List<ClinicSearchResultShort> getAlike(Clinic clinic);

	public Map<String, Object> getListForSuperuser(Long clinicId, Long specialityId, Long regionId,
	        Long accountTypeId, String state,
	        String createdBy, String inactiveForLast10Days, String editedProfile,
	        String visitedProfile,
	        String paidPackage,
	        String orderBy, int pageNumber, String beginning, String end);

	public ClinicUserDTO getClinicUser(Long clinic_id);

	Clinic saveClinicUser(ClinicUserDTO dto, UserDetails userDetails, boolean isAdmin) throws IllegalDataException;

	Clinic createClinicUser(ClinicUserDTO dto, UserDetails userDetails, boolean isAdmin)
	        throws IllegalDataException;

	public void changePackage(long clinicId, Long user_id, long accountTypeId, String validity)
	        throws IllegalDataException;

	void changeRatingAndReviewNumber(Long clinicId, int rating, int reviewNumber)
            throws IllegalDataException;

	public List<Option> getClinicNames(String input);

	void update(Clinic clinic);
}
