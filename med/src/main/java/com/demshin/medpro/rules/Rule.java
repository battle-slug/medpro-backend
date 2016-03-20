package com.demshin.medpro.rules;

public interface Rule {
	boolean validate(String password);
	String getMessage();
}
