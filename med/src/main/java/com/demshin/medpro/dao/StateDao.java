package com.demshin.medpro.dao;

import com.demshin.medpro.entities.State;

public interface StateDao extends GenericDao {
	State getStateByName(String name);
}
