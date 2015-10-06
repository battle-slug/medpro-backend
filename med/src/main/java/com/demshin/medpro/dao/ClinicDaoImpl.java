package com.demshin.medpro.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;

import org.springframework.stereotype.Repository;

import com.demshin.medpro.entities.Clinic;

@Repository
public class ClinicDaoImpl implements ClinicDao {

	@PersistenceContext
	EntityManager entityManager;

	@Override
	public void saveClinic(Clinic clinic) {
		entityManager.persist(clinic);
	}

	@Override
	public boolean deleteClinic(Clinic clinic) {
		entityManager.remove(clinic);
		return true;
	}

	@Override
	public Clinic editClinic(Clinic clinic) {
		entityManager.merge(clinic);
		return clinic;
	}

	@Override
	public Clinic findClinic(Long id) {
		return entityManager.find(Clinic.class, id);
	}

	@Override
	public List<Clinic> getAllClinics() {
		TypedQuery<Clinic> query = entityManager.createQuery("select e from Clinic e", Clinic.class);
		return query.getResultList();
	}

}
