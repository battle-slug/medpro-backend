package com.demshin.medpro.service;

import com.demshin.medpro.entities.Counters;

public interface CountersService {
	
	public Counters get();

	boolean add(Counters counters);

    void save(Counters counters);
}
