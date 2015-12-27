package com.demshin.medpro.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.demshin.medpro.dao.DistrictDao;
import com.demshin.medpro.entities.District;
import com.demshin.medpro.entities.Region;

@Service
@Transactional
public class DistrictServiceImpl implements DistrictService {
	
	@Autowired
	private DistrictDao dao;
	
	@Autowired
	private RegionService regService;

	public DistrictServiceImpl() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public void create(final District entity) {
		dao.saveDistrict(entity);
	}

	@Override
	public List<District> getAll() {
		return dao.getAllDistricts();
	}

	@Override
	public District get(Long id) {
		return dao.findDistrict(id);
	}

	@Override
	public boolean delete(Long id) {
		District tempDist = dao.findDistrict(id);
		if (tempDist != null) {
			for (Region reg: tempDist.getRegions()) {
				regService.delete(reg.getRegion_id());
			}
			dao.deleteDistrict(tempDist);
			return true;
		}
		return false;
	}

	@Override
	public void edit(District district) {
		dao.editDistrict(district);
	}

	@Override
	public District getByRegion(Long id) {
		return dao.getByRegion(id);
	}
	
	

}
