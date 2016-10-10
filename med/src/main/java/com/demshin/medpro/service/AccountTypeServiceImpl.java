package com.demshin.medpro.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.demshin.medpro.dao.AccountTypeDao;
import com.demshin.medpro.entities.AccountType;

@Service
@Transactional
public class AccountTypeServiceImpl implements AccountTypeService {

	@Autowired
	AccountTypeDao dao;

	@Override
	public AccountType findById(Long id) {
		return dao.findById(id);
	}

	@Override
	public AccountType create(AccountType accountType) {
		return dao.create(accountType);
	}

	@Override
	public AccountType update(AccountType accountType) {
		return dao.update(accountType);
	}

	@Override
	public AccountType findByName(String name) {
		return dao.findByName(name);
	}

	@Override
	public List<AccountType> findAll() {
		return dao.findAll();
	}

}
