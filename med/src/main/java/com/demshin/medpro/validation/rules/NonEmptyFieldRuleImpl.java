package com.demshin.medpro.validation.rules;

import org.springframework.stereotype.Component;

@Component
public class NonEmptyFieldRuleImpl implements NonEmptyFieldRule {

	private final String MESSAGE = "Requested field value should not be empty";

	@Override
	public boolean validate(String fieldValue) {
		return fieldValue != null && fieldValue.length() > 0;
	}

	@Override
	public String getMessage() {
		return this.MESSAGE;
	}

}
