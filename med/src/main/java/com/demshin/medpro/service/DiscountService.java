package com.demshin.medpro.service;

import java.util.Map;

import com.demshin.medpro.dto.Results;
import com.demshin.medpro.entities.Promo;
import com.demshin.medpro.exception.IllegalDataException;

public interface DiscountService {
	Results getByClinicAndSpecialityAndRegion(String clinic_id, String speciality_id,
	        String region_id, int pageSize, int pageNumber);

	Promo create(Promo promo, Long clinicId) throws IllegalDataException;

	Promo save(Promo promo, Long clinicId) throws IllegalDataException;

	Map<String, Object> getByFilter(Long clinicId, Long specialityId, String beginning, String end,
	        String state, String orderBy, Integer pageNumber);

	Promo get(long id);

	void delete(Long promoId, Long currentClinicId) throws IllegalDataException;
}
