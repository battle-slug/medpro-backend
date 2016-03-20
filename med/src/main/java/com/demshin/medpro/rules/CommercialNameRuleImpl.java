package com.demshin.medpro.rules;

import org.springframework.stereotype.Component;

@Component
public class CommercialNameRuleImpl implements CommercialNameRule {

	private final String MESSAGE = "Clinic name must contain at least 3 letters";
	private static final String COMMERCIAL_NAME_REGEX = "{3,}";

	@Override
	public boolean validate(String name) {
		return (name != null && name.length() >2);
	}

	@Override
	public String getMessage() {
		return this.MESSAGE;
	}

}
