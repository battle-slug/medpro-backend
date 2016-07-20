package com.demshin.medpro.validation;

import java.util.List;

public interface ValidationService {
	public List<String> validatePassword(String password);
	public List<String> validateEmail(String email);
	public List<String> validatePhone(String phone);
	public List<String> validateNotEmptyField(Object fieldValue, String fieldName);
	public List<String> validateNif(String nif);
}
