package com.demshin.medpro.validators;

import java.util.List;

public interface UserValidationService extends ValidationService {
	List<String> validateLogin(String login);
}
