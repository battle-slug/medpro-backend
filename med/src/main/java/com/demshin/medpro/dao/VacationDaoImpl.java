package com.demshin.medpro.dao;

import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TemporalType;
import javax.persistence.TypedQuery;

import org.joda.time.DateTime;
import org.springframework.stereotype.Repository;

import com.demshin.medpro.entities.Vacation;
@Repository
public class VacationDaoImpl implements VacationDao {

	@PersistenceContext
	private EntityManager em;
	
	@Override
	public List<Vacation> getAllByDoctorAndClinic(Long doctor_id, Long clinic_id, Date startingDay, Date endingDay) {
		TypedQuery<Vacation> query = em.createQuery("select v from Vacation v join v.clinic vc join v.doctor vd where vc.clinic_id=:clinic_id and vd.doctor_id=:doctor_id and v.endingdate>=:startingDay and v.startingdate<=:endingDay", Vacation.class);
		query.setParameter("doctor_id", doctor_id);
		query.setParameter("clinic_id", clinic_id);
		query.setParameter("startingDay", startingDay, TemporalType.TIMESTAMP);
		query.setParameter("endingDay", endingDay, TemporalType.TIMESTAMP);
		return query.getResultList();
	}

	@Override
	public Vacation create(Vacation vacation) {
		em.persist(vacation);
		em.flush();
		return vacation;
	}

}
