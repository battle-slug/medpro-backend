package com.demshin.medpro.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import com.demshin.medpro.entities.Doctor;

@Component
@Repository
public class DoctorDaoImpl implements DoctorDao {

	@PersistenceContext
	EntityManager entityManager;
	
	public DoctorDaoImpl() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public void saveDoctor(Doctor doctor) {
		entityManager.persist(doctor);
	}

	@Override
	public boolean deleteDoctor(Doctor doctor) {
		entityManager.remove(doctor);
		return true;
	}

	@Override
	public Doctor editDoctor(Doctor doctor) {
		entityManager.merge(doctor);
		return doctor;
	}

	@Override
	public Doctor findDoctor(Long id) {
		return entityManager.find(Doctor.class, id);
	}

	@Override
	public List<Doctor> getAllDoctors() {
		TypedQuery<Doctor> query = entityManager.createQuery("select e from Doctor e", Doctor.class);
		return query.getResultList();
	}

	public EntityManager getEntityManager() {
		return entityManager;
	}

	public void setEntityManager(EntityManager entityManager) {
		this.entityManager = entityManager;
	}

}
