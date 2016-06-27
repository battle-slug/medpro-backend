package com.demshin.medpro.validation.rules;

import org.springframework.stereotype.Component;

@Component
public class PasswordCharsRule implements PasswordRule {

	private final String MESSAGE = "Password must consist of a mixture of lowercase letters and numerical digits only, with at least one of each";
	private static final String LOWERCASE = ".*[a-z]+.*";
	private static final String UPPERCASE = ".*[A-Z]+.*";
	private static final String NUMBERS = ".*[0-9]+.*";
	private static final String NON_WORD = ".*[\\W|_]+.*";

	@Override
	public boolean validate(String password) {
		return (password != null && password.matches(LOWERCASE) && !password.matches(UPPERCASE)
				&& password.matches(NUMBERS) && !password.matches(NON_WORD));
	}

	@Override
	public String getMessage() {
		return this.MESSAGE;
	}

}
