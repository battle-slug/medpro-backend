package com.demshin.medpro.service;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demshin.medpro.dao.InsuranceCompanyDao;
import com.demshin.medpro.entities.InsuranceCompany;

@Service
@Transactional
public class InsuranceCompanyServiceImpl implements InsuranceCompanyService {

	@Autowired
	InsuranceCompanyDao dao;

	@Override
	public List<InsuranceCompany> getAll() {

		return dao.getAll();
	}

	@Override
	public InsuranceCompany get(Long id) {
		
		return (InsuranceCompany) dao.find(id);
	}

	@Override
	public List<InsuranceCompany> getByClinicId(Long clinicId) {
		return dao.getByClinicId(clinicId);
	}

}
