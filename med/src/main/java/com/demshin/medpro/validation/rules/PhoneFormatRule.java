package com.demshin.medpro.validation.rules;

import org.springframework.stereotype.Component;

@Component
public class PhoneFormatRule implements PhoneRule {

	private final String MESSAGE = "Phone number must contain 9 digits";
	private static final String PHONE_REGEX = "^[+]?[(]?[0-9]{3}[)]?[-\\s.]?[0-9]{3}[-\\s.]?[0-9]{4,6}$";

	@Override
	public boolean validate(String phone) {
		return (phone != null && phone.matches(PHONE_REGEX));
	}

	@Override
	public String getMessage() {
		return this.MESSAGE;
	}

}
