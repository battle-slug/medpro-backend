package com.demshin.medpro.dao;

import java.util.List;

import com.demshin.medpro.entities.District;

public interface DistrictDao {
	public void saveDistrict(District district);

	public boolean deleteDistrict(District district);

	public District editDistrict(District district);

	public District findDistrict(Long id);

	public List<District> getAllDistricts();

	public District getByRegion(Long id);
}
