package com.demshin.medpro.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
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
				"select s from Schedule s join fetch s.days join s.clinic sc join s.doctor sd where sc.clinic_id=:clinic_id and sd.doctor_id=:doctor_id",
				Schedule.class);
		query.setParameter("doctor_id", doctor_id);
		query.setParameter("clinic_id", clinic_id);
		return query.getResultList();
	}

	@Override
	public List<Schedule> getActiveByDoctorAndClinic(Long doctor_id, Long clinic_id) {
		// TODO Auto-generated method stub
		return null;
	}

}
