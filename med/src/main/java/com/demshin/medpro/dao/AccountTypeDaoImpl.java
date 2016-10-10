package com.demshin.medpro.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.demshin.medpro.entities.AccountType;

@Repository
public class AccountTypeDaoImpl implements AccountTypeDao {
	private static final Logger logger = LoggerFactory.getLogger(AccountTypeDaoImpl.class);
	@PersistenceContext
	EntityManager em;

	@Override
	public AccountType findById(Long id) {
		AccountType accountType = null;
		accountType = em.find(AccountType.class, id);
		if (accountType == null) {
			logger.info("AccountType with id {} not found, returning", id);
		} else {
			logger.info("Found AccountType with id {}, returning", id);
		}
		return accountType;
	}

	@Override
	public AccountType create(AccountType accountType) {
		logger.info("Creating new AccountType {}", accountType);
		accountType = em.merge(accountType);
		logger.info("Successfully created new AccountType {}", accountType);
		return accountType;
	}

	@Override
	public AccountType update(AccountType accountType) {
		logger.info("Updating new AccountType {}", accountType);
		accountType = em.merge(accountType);
		logger.info("Successfully updated new AccountType {}", accountType);
		return accountType;
	}

	@Override
	public AccountType findByName(String name) {
		AccountType accountType = null;
		logger.info("Fetching AccountType with name {}", name);
		TypedQuery<AccountType> query = em.createQuery(
		        "select d from AccountType d where d.name like :name", AccountType.class);
		query.setParameter("name", name);
		try {
			accountType = query.getSingleResult();
			logger.info("Returning AccountType {}", accountType);
		} catch (NoResultException e) {
			logger.info("No AccountType found with name {}", name);
		}
		return accountType;
	}

	@Override
	public List<AccountType> findAll() {
		TypedQuery<AccountType> query = em.createQuery("select i from AccountType i",
		        AccountType.class);
		List<AccountType> at = new ArrayList<AccountType>();
		try {
			at = query.getResultList();
		} catch (NoResultException e) {
			logger.info("No AccountType found in db. At all.");
		}
		return at;
	}

}
