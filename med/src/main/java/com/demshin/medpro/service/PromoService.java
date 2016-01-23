package com.demshin.medpro.service;

import com.demshin.medpro.dto.Results;
import com.demshin.medpro.entities.Promo;

public interface PromoService {
	public Results getByClinicAndSpecialityAndRegion(String clinic_id, String speciality_id, String region_id, int pageSize, int pageNumber);

	public Promo create(Promo promo);

	public Promo edit(Promo promo);
}
