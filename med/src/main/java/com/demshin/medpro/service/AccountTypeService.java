package com.demshin.medpro.service;

import java.util.List;

import com.demshin.medpro.entities.AccountType;

public interface AccountTypeService {
	AccountType findById(Long id);

	AccountType create(AccountType accountType);

	AccountType update(AccountType accountType);

	AccountType findByName(String name);

	List<AccountType> findAll();
}
