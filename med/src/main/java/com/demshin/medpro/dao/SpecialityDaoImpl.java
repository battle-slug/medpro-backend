package com.demshin.medpro.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;

import org.hibernate.Hibernate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import com.demshin.medpro.controller.ClinicAdminRestController;
import com.demshin.medpro.entities.Speciality;

@Component
@Repository
public class SpecialityDaoImpl implements SpecialityDao {
	private static final Logger logger = LoggerFactory.getLogger(ClinicAdminRestController.class);
	
	@PersistenceContext
	private EntityManager entityManager;
	
	

	public SpecialityDaoImpl() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public void saveSpeciality(Speciality speciality) {
		entityManager.persist(speciality);
		entityManager.flush();
	}

	@Override
	public boolean deleteSpeciality(Speciality speciality) {
		entityManager.remove(speciality);
		entityManager.flush();
		return true;
	}

	@Override
	public Speciality editSpeciality(Speciality speciality) {
		entityManager.merge(speciality);
		entityManager.flush();
		return speciality;
	}

	@Override
	public Speciality findSpeciality(Long id) {
		Speciality speciality = entityManager.find(Speciality.class, id);
//		if (speciality != null) {
//			Hibernate.initialize(speciality.getDescription());
//		}
 		return speciality;
	}

	@Override
	public List<Speciality> getAllSpecialities() {
		TypedQuery<Speciality> query = entityManager.createQuery("select e from Speciality e", Speciality.class);
		return query.getResultList();
	}

	public EntityManager getEntityManager() {
		return entityManager;
	}

	public void setEntityManager(EntityManager entityManager) {
		this.entityManager = entityManager;
	}

}
