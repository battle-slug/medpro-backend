package com.demshin.medpro.dao;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;

import org.springframework.stereotype.Repository;

import com.demshin.medpro.entities.Speciality;
import com.demshin.medpro.entities.SpecialityDescription;
@Repository
public class SpecialityDescriptionDaoImpl implements SpecialityDescriptionDao {

	@PersistenceContext
	EntityManager entityManager;
	
	@Override
	public SpecialityDescription getBySpecialityId(Long speciality_id) {
		TypedQuery<SpecialityDescription> query = entityManager.createQuery("select e from SpecialityDescription e where speciality_id=:speciality_id", SpecialityDescription.class);
		query.setParameter("speciality_id", speciality_id);
		query.setMaxResults(1);
		return query.getSingleResult();
	}

}
