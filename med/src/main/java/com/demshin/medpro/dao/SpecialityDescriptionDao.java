package com.demshin.medpro.dao;

import com.demshin.medpro.entities.SpecialityDescription;

public interface SpecialityDescriptionDao {
	public SpecialityDescription getBySpecialityId(Long speciality_id);
}
