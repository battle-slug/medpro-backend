package com.demshin.medpro.dao;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.demshin.medpro.entities.Clinic;
import com.demshin.medpro.entities.ClinicSuperuser;

public interface ClinicDao extends GenericDao {
	Clinic findLazy(Long id);

	List<ClinicSuperuser> getListForSuperuser(Map<String, Object> params);

	long countForSuperuser(HashMap<String, Object> params);

	List<ClinicSuperuser> getByName(String input);
}
