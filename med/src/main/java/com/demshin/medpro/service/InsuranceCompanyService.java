package com.demshin.medpro.service;

import java.util.List;

import com.demshin.medpro.entities.InsuranceCompany;

public interface InsuranceCompanyService {
	List<InsuranceCompany> getAll();

	InsuranceCompany get(Long id);

	List<InsuranceCompany> getByClinicId(Long clinicId);
}
