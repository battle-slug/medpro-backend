package com.demshin.medpro.dao;

import java.util.List;
import java.util.Map;

public interface GenericDao<T> {
	
	long count(Map params);
	
	long countBySpecialityAndRegion(Map params, Long speciality_id, Long region_id);
	
	long countByRegion(Map params, Long region_id);
	
	long countBySpeciality(Map params, Long speciality_id);

	T create(T t);

	T find(Object id);

	void delete(Object id);

	T update(T t);
	
	List<T> getListBySpecialityAndRegion(Map params, Long speciality_id, Long region_id, Integer pageSize,
			Integer pageNumber, String orderBy);
	
	List<T> getListBySpeciality(Map params, Long speciality_id, Integer pageSize,
			Integer pageNumber, String orderBy);
	
	List<T> getListByRegion(Map params, Long region_id, Integer pageSize,
			Integer pageNumber, String orderBy);

	List<T> getList(Map params, Integer pageSize, Integer pageNumber, String orderBy);
}
