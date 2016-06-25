package com.demshin.medpro.dao;

import javax.persistence.NoResultException;
import javax.persistence.TypedQuery;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.demshin.medpro.entities.Clinic;

@Repository
public class ClinicDaoImpl extends GenericDaoImpl<Clinic> implements ClinicDao {

	private static final Logger logger = LoggerFactory.getLogger(ClinicDaoImpl.class);

	@Override
	public Object find(Object id) {
		logger.info("Fetching clinic with id {}", id);
		TypedQuery<Clinic> query = em.createQuery(
				"select distinct e from Clinic e left outer join fetch e.specialities left outer join fetch e.reviews left outer join fetch e.promos left outer join fetch e.regions left outer join fetch e.insuranceCompanies where e.clinic_id=:clinic_id",
				Clinic.class);
		query.setParameter("clinic_id", id);
		Clinic clinic = null;
		try {
			clinic = query.getSingleResult();
			logger.info("Found clinic with id {}, returning", id);
			return clinic;
		} catch (NoResultException e) {
			logger.warn("Clinic with id {}, not found", id);
		}
		return clinic;
	}

}
