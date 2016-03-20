package com.demshin.medpro.rules;

import org.springframework.stereotype.Component;

@Component
public class LoginFormatRule implements LoginRule {

	private final String MESSAGE = "Login must contain 3-15 letters, numbers, '_', '-' simbols";
	private static final String LOGIN_REGEX = "^[a-z0-9_-]{3,15}$";

	@Override
	public boolean validate(String login) {
		return (login != null && login.matches(LOGIN_REGEX));
	}

	@Override
	public String getMessage() {
		return this.MESSAGE;
	}

}
