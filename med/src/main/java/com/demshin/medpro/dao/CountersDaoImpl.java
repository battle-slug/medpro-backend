package com.demshin.medpro.dao;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;

import org.springframework.stereotype.Repository;

import com.demshin.medpro.entities.Counters;
@Repository
public class CountersDaoImpl implements CountersDao {

	@PersistenceContext
	EntityManager entityManager;

	@Override
	public Counters get() {
		TypedQuery<Counters> query = entityManager.createQuery("SELECT d from Counters d ORDER BY id DESC",
				Counters.class).setFirstResult(0).setMaxResults(1);
		return query.getSingleResult();
	}

	@Override
	public boolean add(Counters counters) {
		entityManager.persist(counters);
		return true;
	}

	@Override
	public Counters save(Counters counters) {
		return entityManager.merge(counters);
	}

}
