package com.demshin.medpro.validators;

import java.util.List;

public interface ValidationService {
	public List<String> validatePassword(String password);
	public List<String> validateEmail(String password);
	public List<String> validatePhone(String password);
}
