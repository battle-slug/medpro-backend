package com.demshin.medpro.service;

import java.util.List;

import com.demshin.medpro.entities.Region;

public interface RegionService {

	public Region create(Region region);

	public List<Region> getAll();

	public Region get(Long id);

	public boolean delete(Long id);

	public Region edit(Region region);
}
