package com.demshin.medpro.service;

import java.util.Map;

import com.demshin.medpro.dto.Results;
import com.demshin.medpro.entities.Promo;
import com.demshin.medpro.exception.IllegalDataException;

public interface PromoService {
	public Results getByClinicAndSpecialityAndRegion(String clinic_id, String speciality_id, String region_id, int pageSize, int pageNumber);

	public Promo create(Promo promo, Long clinicId) throws IllegalDataException;

	public Promo save(Promo promo, Long clinicId) throws IllegalDataException;

	public Map<String, Object> getByFilter(Long specialityId, String beginning, String end,
	        String state, String orderBy, Integer pageNumber);

	public Promo get(long id);
}
