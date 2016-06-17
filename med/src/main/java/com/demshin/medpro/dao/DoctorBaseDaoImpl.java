package com.demshin.medpro.dao;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.demshin.medpro.entities.DoctorBase;
import com.demshin.medpro.exception.IllegalDataException;

@Repository
public class DoctorBaseDaoImpl implements DoctorBaseDao {
	private static final Logger logger = LoggerFactory.getLogger(DoctorBaseDaoImpl.class);

	@PersistenceContext
	protected EntityManager em;

	@Override
	public DoctorBase save(DoctorBase doctorBase) throws IllegalDataException {
		DoctorBase managedDoctorBase = doctorBase;
		if (doctorBase != null) {
			logger.info("Saving DoctorBase with id {}", doctorBase.getDoctor_id());
			managedDoctorBase = em.merge(doctorBase);
			em.flush();
			logger.info("Saving DoctorBase with id {} success", doctorBase.getDoctor_id());
		} else {
			logger.warn("doctorBase is null, nothing to save");
			IllegalDataException ex = new IllegalDataException();
			ex.addCause("doctorBase is null, nothing to save");
			throw ex;
		}
		return managedDoctorBase;
	}

	@Override
	public DoctorBase findById(Long doctorBase_id) {
		logger.info("Fetching doctorBase with id {}", doctorBase_id);
		DoctorBase doctorBase = em.find(DoctorBase.class, doctorBase_id);
		if (doctorBase == null) {
			logger.warn("doctorBase with id {} not found", doctorBase_id);
		} else {
			logger.info("Returning doctorBase with id {}", doctorBase_id);
		}
		return doctorBase;
	}

}
