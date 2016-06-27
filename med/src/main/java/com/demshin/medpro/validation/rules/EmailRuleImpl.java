package com.demshin.medpro.validation.rules;

import org.apache.commons.validator.routines.EmailValidator;
import org.springframework.stereotype.Component;

@Component
public class EmailRuleImpl implements EmailRule {

	private final String MESSAGE = "Email should look like 'name@domain.zone' ";
	private static final String EMAIL_REGEX = "^(.+)@(.+)$";

	@Override
	public boolean validate(String email) {
		EmailValidator validator = EmailValidator.getInstance();
		return validator.isValid(email);
	}

	@Override
	public String getMessage() {
		return this.MESSAGE;
	}

}
