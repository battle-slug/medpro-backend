package com.demshin.medpro.dao;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.demshin.medpro.entities.Clinic;
import com.demshin.medpro.entities.ClinicSearchResultShort;
import com.demshin.medpro.entities.ClinicSuperuser;

public interface ClinicDao {

    Clinic find(Long id);

	Clinic findLazy(Long id);

	List<ClinicSuperuser> getListForSuperuser(Map<String, Object> params);

	long countForSuperuser(HashMap<String, Object> params);

	List<ClinicSuperuser> getByName(String input);

	List<ClinicSearchResultShort> getForSearchByFilter(Map<String, Object> params, Integer pageSize,
                                                       Integer pageNumber, String orderBy);

    long countForSearchByFilter(Map<String, Object> params);

    Clinic update(Clinic clinic);

    Object create(Object t);
}
