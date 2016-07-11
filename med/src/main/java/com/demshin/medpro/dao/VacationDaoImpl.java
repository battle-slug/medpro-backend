package com.demshin.medpro.dao;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;
import javax.persistence.TemporalType;
import javax.persistence.TypedQuery;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.demshin.medpro.entities.Vacation;

@Repository
public class VacationDaoImpl implements VacationDao {
	private static final Logger logger = LoggerFactory.getLogger(VacationDaoImpl.class);
	@PersistenceContext
	private EntityManager em;

	@Override
	public Vacation create(Vacation vacation) {
		em.persist(vacation);
		em.flush();
		return vacation;
	}

	@Override
	public List<Vacation> getAllByDoctorProfileIdAndDates(Long doctorProfileId, Date startingDay, Date endingDay) {
		logger.info("Fetching all vacations for doctor profile with id {} for the period from {} to {}", Arrays.asList(doctorProfileId, startingDay, endingDay));
		TypedQuery<Vacation> query = em.createQuery(
				"select v from Vacation v where v.doctorprofile_id=:doctorProfileId and v.endingdate>=:startingDay and v.startingdate<=:endingDay",
				Vacation.class);
		query.setParameter("doctorProfileId", doctorProfileId);
		query.setParameter("startingDay", startingDay, TemporalType.TIMESTAMP);
		query.setParameter("endingDay", endingDay, TemporalType.TIMESTAMP);
		List<Vacation> vacations = new ArrayList<>();
		try {
			vacations = query.getResultList();
		} catch (NoResultException e) {
			logger.info("Doctor profile with id: {} doesn't have vacations for the period from {} to {}", Arrays.asList(doctorProfileId, startingDay, endingDay));
		}
		logger.info("Returning vacations list of size {} for doctor profile with id: {} for the period from {} to {}", Arrays.asList(vacations.size(), doctorProfileId, startingDay, endingDay));
		return vacations;
	}

	@Override
	public List<Vacation> getAllByDoctorProfileId(Long doctorProfileId) {
		logger.info("Fetching all vacations for doctor profile with id {}", doctorProfileId);
		TypedQuery<Vacation> query = em.createQuery("select v from Vacation v where v.doctorprofile_id=:doctorProfileId",
				Vacation.class);
		query.setParameter("doctorProfileId", doctorProfileId);
		List<Vacation> vacations = new ArrayList<>();
		try {
			vacations = query.getResultList();
		} catch (NoResultException e) {
			logger.info("Doctor profile with id: {} doesn't have vacations", doctorProfileId);
		}
		logger.info("Returning vacations list of size {} for doctor profile with id: {}", vacations.size(),
				doctorProfileId);
		return vacations;
	}

}
