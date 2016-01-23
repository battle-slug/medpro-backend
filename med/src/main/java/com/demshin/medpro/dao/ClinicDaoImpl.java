package com.demshin.medpro.dao;

import javax.persistence.TypedQuery;

import org.springframework.stereotype.Repository;

import com.demshin.medpro.entities.Clinic;

@Repository
public class ClinicDaoImpl extends GenericDaoImpl<Clinic>implements ClinicDao {
	@Override

	public Object find(Object id) {
		TypedQuery<Clinic> query = em.createQuery(
				"select distinct e from Clinic e left outer join fetch e.specialities left outer join fetch e.reviews left outer join fetch e.promos left outer join fetch e.regions where e.clinic_id=:clinic_id",
				Clinic.class);
		query.setParameter("clinic_id", id);
		Clinic clinic = query.getSingleResult();
		return clinic;
	}

}
