//package com.demshin.medpro.service;
//
//import java.util.List;
//import java.util.Map;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import com.demshin.medpro.dao.PriceDao;
//import com.demshin.medpro.entities.Price;
//
//@Service
//@Transactional
//public class PriceServiceImpl implements PriceService {
//
//	@Autowired PriceDao dao;
//	
//	@Override
//	public List<Price> getByClinic(Long id) {	
//		return dao.getByClinic(id);
//	}
//
//	@Override
//	public List<Price> getByRegionAndSpeciality(Map params, Long speciality_id, Long region_id, Integer pageSize,
//			Integer pageNumber, String orderBy) { 
//		return dao.getListBySpecialityAndRegion(params, speciality_id, region_id, pageSize, pageNumber, orderBy);
//	}
//
//}
