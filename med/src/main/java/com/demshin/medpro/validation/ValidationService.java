package com.demshin.medpro.validation;

import java.util.List;

public interface ValidationService {
	List<String> validatePassword(String password);
	List<String> validateEmail(String email);
	List<String> validatePhone(String phone);
	List<String> validateNotEmptyField(Object fieldValue, String fieldName);
	List<String> validateNif(String nif);
}
