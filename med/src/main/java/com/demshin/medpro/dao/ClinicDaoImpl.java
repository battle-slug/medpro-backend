package com.demshin.medpro.dao;

import org.hibernate.Hibernate;
import org.springframework.stereotype.Repository;

import com.demshin.medpro.entities.Clinic;

@Repository
public class ClinicDaoImpl extends GenericDaoImpl<Clinic>implements ClinicDao {
	@Override

	public Object find(Object id) {
		Clinic clinic = this.em.find(Clinic.class, id);
		Hibernate.initialize(clinic.getClinicProfile());
		Hibernate.initialize(clinic.getSpecialities());
		Hibernate.initialize(clinic.getDoctors());
		return clinic;
	}
}
