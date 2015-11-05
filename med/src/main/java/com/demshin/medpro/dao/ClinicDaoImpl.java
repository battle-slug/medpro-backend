package com.demshin.medpro.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;

import org.hibernate.Hibernate;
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
		Clinic clinic = entityManager.find(Clinic.class, id);
		if (clinic != null) {
			Hibernate.initialize(clinic.getDoctors());
		}
		return clinic;
	}

	@Override
	public List<Clinic> getAllClinics() {
		TypedQuery<Clinic> query = entityManager.createQuery("select e from Clinic e", Clinic.class);
		return query.getResultList();
	}

	@Override
	public List<Clinic> getClinicsByRegion(Long region_id) {
		TypedQuery<Clinic> query = entityManager
				.createQuery("select d from Clinic d join d.regions r where r.region_id=:region_id", Clinic.class);
		query.setParameter("region_id", region_id);
		return query.getResultList();
	}

	@Override
	public List<Clinic> getClinicsBySpeciality(Long speciality_id) {
		TypedQuery<Clinic> query = entityManager.createQuery(
				"select d from Clinic d join d.specialities s where s.speciality_id=:speciality_id", Clinic.class);
		query.setParameter("speciality_id", speciality_id);
		return query.getResultList();
	}

	@Override
	public List<Clinic> getClinicsByRegionAndSpeciality(Long region_id, Long speciality_id) {
		TypedQuery<Clinic> query = entityManager.createQuery(
				"select d from Clinic d join d.regions r join d.specialities s where r.region_id=:region_id and s.speciality_id=:speciality_id",
				Clinic.class);
		query.setParameter("region_id", region_id);
		query.setParameter("speciality_id", speciality_id);
		return query.getResultList();
	}

	@Override
	public List<Clinic> getClinicsByDistricts(Long district_id) {
		// TODO Auto-generated method stub
		return null;
	}

}
