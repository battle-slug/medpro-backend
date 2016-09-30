package com.demshin.medpro.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.demshin.medpro.entities.Patient;

@Repository
public class PatientDaoImpl implements PatientDao {

	@PersistenceContext
	protected EntityManager em;
	private static final Logger logger = LoggerFactory.getLogger(PatientDaoImpl.class);

	@Override
	public List<Patient> getByName(String name) {
		logger.info("Fetching patient with name {}", name);
		TypedQuery<Patient> query = em.createQuery(
		        "select d from Patient d where d.name like concat('%', :input, '%')",
		        Patient.class);
		query.setParameter("input", name).setMaxResults(5);
		List<Patient> patients = new ArrayList<>();
		try {
			patients = query.getResultList();
			logger.info("Returning {} patients by name", patients.size(), name);
		} catch (NoResultException e) {
			logger.info("No patients found with name {}", name);
		}
		return patients;
	}

	@Override
	public List<Patient> getPatientsByPhone(String phone) {
		logger.info("Fetching patients by phone {}", phone);
		TypedQuery<Patient> query = em.createQuery(
		        "select d from Patient d where d.phone like concat('%', :phone, '%')",
		        Patient.class);
		query.setParameter("phone", phone).setMaxResults(5);
		List<Patient> patients = new ArrayList<>();
		try {
			patients = query.getResultList();
			logger.info("Returning {} patients with phone {}", patients.size(), phone);
		} catch (NoResultException e) {
			logger.info("No patients found with phone {}", phone);
		}
		return patients;
	}

}
