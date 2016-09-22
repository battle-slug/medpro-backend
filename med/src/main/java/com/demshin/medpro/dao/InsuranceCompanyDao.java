package com.demshin.medpro.dao;

import java.util.List;

import com.demshin.medpro.entities.InsuranceCompany;

public interface InsuranceCompanyDao extends GenericDao {
	List<InsuranceCompany> getAll();
	List<InsuranceCompany> getByClinicId(Long clinicId);
}
