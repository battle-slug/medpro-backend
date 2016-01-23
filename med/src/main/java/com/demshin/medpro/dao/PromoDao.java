package com.demshin.medpro.dao;

import java.util.List;

import com.demshin.medpro.entities.Promo;

public interface PromoDao {
	public List<Promo> getByClinicAndSpeciality(Long clinic_id, Long speciality_id);

	public List<Promo> getBySpecialityAndRegion(Long speciality_id, Long region_id, int pageSize, int pageNumber);

	public Promo create(Promo promo);

	public Promo edit(Promo promo);

	public long countBySpecialityAndRegion(Long speciality_id, Long region_id);
}
