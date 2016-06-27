package com.demshin.medpro.validation.rules;

import java.util.regex.Pattern;

import org.springframework.stereotype.Component;

//@Component
public class PasswordRepeatingSequenceRule implements PasswordRule {
	private final String MESSAGE = "Password must not contain any sequence of characters immediately followed by the same sequence";
	private static final String NO_REPEATING_SEQUENCE = "(.+)\\1+";

	@Override
	public boolean validate(String password) {
		if (password != null && !Pattern.compile(NO_REPEATING_SEQUENCE).matcher(password).find())
			return true;
		return false;
	}

	@Override
	public String getMessage() {
		// TODO Auto-generated method stub
		return this.MESSAGE;
	}

}
