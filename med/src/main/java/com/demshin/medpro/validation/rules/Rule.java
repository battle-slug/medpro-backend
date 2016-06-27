package com.demshin.medpro.validation.rules;

public interface Rule {
	boolean validate(String password);
	String getMessage();
}
