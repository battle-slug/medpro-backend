package com.demshin.medpro.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;

import org.springframework.stereotype.Repository;

import com.demshin.medpro.entities.DoctorPrice;

@Repository
public class DoctorPriceDaoImpl implements DoctorPriceDao {

	@PersistenceContext
	protected EntityManager em;

	@Override
	public List<DoctorPrice> getByClinicId(Long id) {
		TypedQuery<DoctorPrice> query = em.createQuery(
				"select d from DoctorPrice d left outer join fetch d.specialities where d.clinic_id=:clinic_id",
				DoctorPrice.class);
		query.setParameter("clinic_id", id);
		return query.getResultList();
	}

	public List<DoctorPrice> getByClinicAndSpeciality(Long clinic_id, Long speciality_id) {
		TypedQuery<DoctorPrice> query = em.createQuery(
				"select d from DoctorPrice d left outer join fetch d.specialities ds where d.clinic_id=:clinic_id and ds.speciality_id=:speciality_id ",
				DoctorPrice.class);
		query.setParameter("clinic_id", clinic_id);
		query.setParameter("speciality_id", speciality_id);
		return query.getResultList();
	}

}
