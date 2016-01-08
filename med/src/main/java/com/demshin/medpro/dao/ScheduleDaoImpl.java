package com.demshin.medpro.dao;

import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TemporalType;
import javax.persistence.TypedQuery;

import org.springframework.stereotype.Repository;

import com.demshin.medpro.entities.Schedule;

@Repository
public class ScheduleDaoImpl implements ScheduleDao {

	@PersistenceContext
	protected EntityManager em;

	@Override
	public List<Schedule> getAllByDoctorAndClinic(Long doctor_id, Long clinic_id) {
		TypedQuery<Schedule> query = em.createQuery(
				"select distinct s from Schedule s join fetch s.days join s.clinic sc join s.doctor sd where sc.clinic_id=:clinic_id and sd.doctor_id=:doctor_id and s.validity>=:today order by s.startingFrom asc",
				Schedule.class);
		query.setParameter("doctor_id", doctor_id);
		query.setParameter("clinic_id", clinic_id);
		query.setParameter("today", new Date(), TemporalType.DATE);
		return query.getResultList();
	}

	@Override
	public List<Schedule> getActiveByDoctorAndClinic(Long doctor_id, Long clinic_id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Schedule create(Schedule schedule) {
		em.persist(schedule);
		em.flush();
		return schedule;
	}

}
