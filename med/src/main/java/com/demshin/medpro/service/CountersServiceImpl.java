package com.demshin.medpro.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.demshin.medpro.dao.CountersDao;
import com.demshin.medpro.entities.Counters;
@Service
@Transactional
public class CountersServiceImpl implements CountersService{
	
	@Autowired
	CountersDao countersDao;

	@Override
	public Counters get() {
		return countersDao.get();
	}

	@Override
	public boolean add(Counters counters) {
		return countersDao.add(counters);
	}

	@Override
	public void save(Counters counters) {
		countersDao.save(counters);
	}

}
