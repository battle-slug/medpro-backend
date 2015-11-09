package com.demshin.medpro.dao;

import java.util.Map;

public interface GenericDao<T> {
	long count(Map params);

	T create(T t);

	T find(Object id);

	void delete(Object id);

	T update(T t);
}
