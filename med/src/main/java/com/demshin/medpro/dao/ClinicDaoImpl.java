package com.demshin.medpro.dao;

import javax.persistence.TypedQuery;

import org.hibernate.Hibernate;
import org.springframework.stereotype.Repository;

import com.demshin.medpro.entities.Clinic;
import com.demshin.medpro.entities.Doctor;

@Repository
public class ClinicDaoImpl extends GenericDaoImpl<Clinic>implements ClinicDao {
	@Override

	public Object find(Object id) {
		// TypedQuery<Clinic> query = em.createQuery("select distinct e from
		// Clinic e left outer join fetch e.doctors where
		// e.clinic_id=:clinic_id", Clinic.class);
		// query.setParameter("clinic_id", id);
		// Clinic clinic = query.getSingleResult();
		Clinic clinic = this.em.find(Clinic.class, id);
		Hibernate.initialize(clinic.getSpecialities());
		Hibernate.initialize(clinic.getDoctors());
		Hibernate.initialize(clinic.getReviews());
		return clinic;
	}
}
