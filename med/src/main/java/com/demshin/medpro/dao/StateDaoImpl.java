package com.demshin.medpro.dao;

import javax.persistence.NoResultException;
import javax.persistence.NonUniqueResultException;
import javax.persistence.TypedQuery;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.demshin.medpro.entities.State;

@Repository
public class StateDaoImpl extends GenericDaoImpl<State> implements StateDao {
	private static final Logger logger = LoggerFactory.getLogger(StateDaoImpl.class);

	@Override
	public State getStateByName(String name) {
		logger.debug("Trying to find State by name: {}", name);
		State state = null;
		TypedQuery<State> query = em.createQuery("select u from State u where u.type=:name", State.class);
		query.setParameter("name", name);
		try {
			state = query.getSingleResult();
		} catch (NoResultException e) {
			logger.debug("State {} doesn't exist", name);
		} catch (NonUniqueResultException e) {
			logger.debug("More than one State with name {} exist", name);
		}
		logger.debug("Returning State by name: {}", name);
		return state;
	}

}
