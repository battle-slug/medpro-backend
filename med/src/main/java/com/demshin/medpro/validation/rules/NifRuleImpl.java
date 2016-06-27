package com.demshin.medpro.validation.rules;

import org.springframework.stereotype.Component;

@Component
public class NifRuleImpl implements NifRule {

	private final String MESSAGE = "NIF must contain 9 digits";
	private static final String NIF_ONLY_9_DIGITS = "^[0-9]{9,9}";

	@Override
	public boolean validate(String nif) {
		if (nif != null && nif.matches(NIF_ONLY_9_DIGITS)) {
			return true;
		}
		return false;
	}

	@Override
	public String getMessage() {
		return this.MESSAGE;
	}

}
