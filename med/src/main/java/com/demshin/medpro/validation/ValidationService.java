package com.demshin.medpro.validation;

import java.util.List;

public interface ValidationService {
	public List<String> validatePassword(String password);
	public List<String> validateEmail(String email);
	public List<String> validatePhone(String phone);
	public List<String> validateNotEmptyField(String fieldValue);
	public List<String> validateNif(String nif);
}
