package com.demshin.medpro.dao;

import com.demshin.medpro.entities.Counters;

public interface CountersDao {
	public Counters get();
	
	public boolean add(Counters counters);

	Counters save(Counters counters);
}
