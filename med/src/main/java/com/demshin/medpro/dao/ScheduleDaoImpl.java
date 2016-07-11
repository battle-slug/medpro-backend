package com.demshin.medpro.dao;

import java.util.ArrayList;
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

import com.demshin.medpro.entities.Schedule;

@Repository
public class ScheduleDaoImpl implements ScheduleDao {
	private static final Logger logger = LoggerFactory.getLogger(ScheduleDaoImpl.class);
	@PersistenceContext
	protected EntityManager em;

	@Override
	public List<Schedule> getAllByDoctorProfileId(Long doctorProfileId) {
		logger.info("Trying to fetch all schedules for doctor profile with id {}", doctorProfileId);
		List<Schedule> schedules = new ArrayList<Schedule>();
		TypedQuery<Schedule> query = em.createQuery(
				"select distinct s from Schedule s join s.doctorProfile sd where "
						+ " sd.doctorprofile_id=:doctorprofile_id order by s.startingFrom asc",
				Schedule.class);
		query.setParameter("doctorprofile_id", doctorProfileId);
		try {
			schedules = query.getResultList();
		} catch (NoResultException e) {
			logger.info("Doctor with profile with id {} doesn't have schedules", doctorProfileId);
		}
		logger.info("Returning schedules list of size {} for doctor with id {}", schedules.size(),
				doctorProfileId);
		return schedules;
	}

	@Override
	public List<Schedule> getActiveByDoctorAndClinic(Long doctor_id, Long clinic_id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Schedule save(Schedule schedule) {
		schedule = em.merge(schedule);
		return schedule;
	}

	@Override
	public Schedule update(Schedule schedule) {
		schedule = em.merge(schedule);
		return schedule;
	}
/**
 * Get all schedules for specific doctor_id (not doctorProfile_id!).
 * Used to get all schedules across all the clinics to create new schedule for new
 * doctorprofile to avoid time overlapping.
 */
	@Override
	public List<Schedule> getAllDoctorSchedules(Long doctor_id) {
		logger.info("Trying to fetch all schedules for doctor with id: {}", doctor_id);
		List<Schedule> schedules = new ArrayList<Schedule>();
		TypedQuery<Schedule> query = em.createQuery(
				"select distinct s from Schedule s join s.doctorProfile sd join sd.doctorBase sdb join fetch s.days where sdb.doctor_id=:doctor_id",
				Schedule.class);
		query.setParameter("doctor_id", doctor_id);
		try {
			schedules = query.getResultList();
		} catch (NoResultException e) {
			logger.info("Doctor with id: {} doesn't have schedules", doctor_id);
		}
		logger.info("Returning schedules list of size {} for doctor with id {}", schedules.size(), doctor_id);
		return schedules;
	}

}
