package com.demshin.medpro.dao;

import java.util.List;

import com.demshin.medpro.entities.Region;

public interface RegionDao {
	public void saveRegion(Region region);

	public boolean deleteRegion(Region region);

	public Region editRegion(Region region);

	public Region findRegion(Long id);

	public List<Region> getAllRegions();
	
}
