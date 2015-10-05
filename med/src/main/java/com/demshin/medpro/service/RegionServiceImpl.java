package com.demshin.medpro.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.demshin.medpro.dao.RegionDao;
import com.demshin.medpro.entities.Region;


@Service
@Transactional
public class RegionServiceImpl implements RegionService {

	@Autowired
	private RegionDao dao;
	
	public RegionServiceImpl() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public Region create(final Region region) {
		dao.saveRegion(region);
		return region;
	}

	@Override
	public List<Region> getAll() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Region get(Long id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean delete(Long id) {
		Region tempReg = dao.findRegion(id);
		if (tempReg != null) {
			dao.deleteRegion(tempReg);
			return true;
		}
		return false;
	}

	@Override
	public Region edit(Region region) {
		dao.editRegion(region);
		return region;
	}

}
