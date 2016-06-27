package com.demshin.medpro.validation.rules;

import org.springframework.stereotype.Component;

@Component
public class GeneralRuleImpl implements GeneralRule {

	private final String MESSAGE = "Field must not be empty";
	
	@Override
	public boolean validate(String value) {
		return (value != null && value.length() >1);
	}

	@Override
	public String getMessage() {
		return this.MESSAGE;
	}

}
