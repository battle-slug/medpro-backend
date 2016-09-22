package com.demshin.medpro.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.NoResultException;
import javax.persistence.Query;
import javax.persistence.TypedQuery;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.demshin.medpro.entities.InsuranceCompany;
import com.demshin.medpro.util.SqlQueries;

@Repository
public class InsuranceCompanyDaoImpl extends GenericDaoImpl<InsuranceCompany>
        implements InsuranceCompanyDao {
	private static final Logger logger = LoggerFactory.getLogger(UserDao.class);

	@Override
	public List<InsuranceCompany> getAll() {
		TypedQuery<InsuranceCompany> query = em.createQuery("select i from InsuranceCompany i",
		        InsuranceCompany.class);
		List<InsuranceCompany> ic = new ArrayList<InsuranceCompany>();
		try {
			ic = query.getResultList();
		} catch (NoResultException e) {
			logger.info("No insurance companies found in db. At all.");
		}
		return ic;
	}

	@Override
	public List<InsuranceCompany> getByClinicId(Long clinicId) {
		logger.info("List of insurance companies requested for clinic ID {}", clinicId);
		Query query = em.createNativeQuery(SqlQueries.INSURANCE_COMPANIES_BY_CLINIC_ID,
		        InsuranceCompany.class);
		query.setParameter("clinicId", clinicId);
		List<InsuranceCompany> insuranceCompanies = new ArrayList<>();
		try {
			insuranceCompanies = query.getResultList();
		} catch (NoResultException e) {
			logger.info("No insurance companies found for clinic ID {}", clinicId);
		}
		return insuranceCompanies;
	}
}
