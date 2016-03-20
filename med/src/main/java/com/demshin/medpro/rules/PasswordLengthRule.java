package com.demshin.medpro.rules;

import org.springframework.stereotype.Component;

@Component
public class PasswordLengthRule implements PasswordRule {

	private final int MIN_LENGTH = 5;
	private final int MAX_LENGTH = 12;
	private final String MESSAGE = "Password length must be between " + MIN_LENGTH + " and " + MAX_LENGTH + " characters in length";

	@Override
	public boolean validate(String password) {
		if (password == null || password.length() < MIN_LENGTH || password.length() > MAX_LENGTH)
			return false;
		return true;
	}

	@Override
	public String getMessage() {
		return this.MESSAGE;
	}

}
