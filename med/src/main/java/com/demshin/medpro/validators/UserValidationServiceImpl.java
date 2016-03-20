package com.demshin.medpro.validators;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.demshin.medpro.rules.LoginRule;

@Service
public class UserValidationServiceImpl extends ValidationServiceImpl implements UserValidationService {
	@Resource
	List<LoginRule> emailRules;

	@Override
	public List<String> validateLogin(String login) {
		return validate(login, "login", emailRules);
	}

}
