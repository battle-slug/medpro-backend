package com.demshin.medpro.service;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demshin.medpro.dao.StateDao;
import com.demshin.medpro.entities.State;

@Service
@Transactional
public class StateServiceImpl implements StateService {
	@Autowired
	StateDao dao;

	public State getByType(String type) {
		return dao.getStateByName(type);
	}
}
