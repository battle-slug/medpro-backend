package com.demshin.medpro.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.demshin.medpro.entities.Day;
import com.demshin.medpro.entities.DayEnriched;
import com.demshin.medpro.util.SqlQueries;

@Repository
public class DayDaoImpl implements DayDao {
	private static final Logger logger = LoggerFactory.getLogger(DayDaoImpl.class);
	@PersistenceContext
	protected EntityManager em;

	@Override
	public List<DayEnriched> getAllDayByDoctorId(Long doctorId) {
		logger.info("Fetching days for doctor_id {}.", doctorId);
		Query query = em.createNativeQuery(SqlQueries.INTERVALS_BY_DOCTOR_ID, DayEnriched.class);
		query.setParameter("doctor_id", doctorId);
		List<DayEnriched> result = new ArrayList<>();
		try {
			result = query.getResultList();
		} catch (NoResultException ex) {
			logger.info("Error fetching days for doctor_id {}: No days found.", doctorId);
		}
		return result;
	}

}
