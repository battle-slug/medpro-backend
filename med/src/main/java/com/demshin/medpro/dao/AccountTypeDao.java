package com.demshin.medpro.dao;

import java.util.List;

import com.demshin.medpro.entities.AccountType;

public interface AccountTypeDao {
	AccountType findById(Long id);

	AccountType create(AccountType accountType);

	AccountType update(AccountType accountType);

	AccountType findByName(String name);

	List<AccountType> findAll();
}
