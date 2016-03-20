package com.demshin.medpro.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.NoResultException;
import javax.persistence.TypedQuery;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.demshin.medpro.entities.InsuranceCompany;

@Repository
public class InsuranceCompanyDaoImpl extends GenericDaoImpl<InsuranceCompany>implements InsuranceCompanyDao {
	private static final Logger logger = LoggerFactory.getLogger(UserDao.class);

	@Override
	public List<InsuranceCompany> getAll() {
		TypedQuery<InsuranceCompany> query = em.createQuery("select i from InsuranceCompany i", InsuranceCompany.class);
		List<InsuranceCompany> ic = new ArrayList<InsuranceCompany>();
		try {
			ic = query.getResultList();
		} catch (NoResultException e) {
			logger.warn("No insurance companies found in db");
		}
		return ic;
	}

}
