package com.demshin.medpro.service;

import java.util.List;

import com.demshin.medpro.entities.District;

public interface DistrictService {

	public void create(final District entity);

	public List<District> getAll();

	public District get(Long id);

	public boolean delete(Long id);

	public void edit(District district);

	public District getByRegion(Long id);

}
