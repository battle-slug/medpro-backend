package com.demshin.medpro.dao;

import java.util.List;

import com.demshin.medpro.entities.Promo;

public interface PromoDao {
	List<Promo> getByClinicAndSpeciality(Long clinic_id, Long speciality_id);

	Promo get(Long id);

	List<Promo> getBySpecialityAndRegion(Long speciality_id, Long region_id, int pageSize,
	        int pageNumber);

	Promo create(Promo promo);

	Promo edit(Promo promo);

	long countBySpecialityAndRegion(Long speciality_id, Long region_id);

	List<Promo> getByFilter(Long clinicId, Long specialityId, String beginning, String end,
	        String state,
	        String orderBy, Integer pageNumber, Integer pageSize);

	long countByFilter(Long clinicId, Long specialityId, String beginning, String end,
	        String state);
}
