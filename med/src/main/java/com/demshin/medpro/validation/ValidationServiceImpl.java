package com.demshin.medpro.validation;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.annotation.Resource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.demshin.medpro.validation.rules.EmailRule;
import com.demshin.medpro.validation.rules.GeneralRule;
import com.demshin.medpro.validation.rules.NifRule;
import com.demshin.medpro.validation.rules.PasswordRule;
import com.demshin.medpro.validation.rules.PhoneRule;
import com.demshin.medpro.validation.rules.Rule;

@Component
public class ValidationServiceImpl implements ValidationService {

	private static final Logger logger = LoggerFactory.getLogger(ValidationServiceImpl.class);

	@Resource
	List<EmailRule> emailRules;

	@Resource
	List<PasswordRule> passwordRules;

	@Resource
	List<PhoneRule> phoneRules;

	@Resource
	List<NifRule> nifRules;

	@Resource
	List<GeneralRule> generalRules;

	protected <T extends Rule> List<String> validate(String toValidate, String name, List<T> rules) {
		logger.info("Validating {}", name);
		List<String> errors = new ArrayList<String>();
		for (Rule rule : rules) {
			if (!rule.validate(toValidate)) {
				errors.add(rule.getMessage());
			}
		}
		logger.info("{} validated with {} errors", name, errors.size());
		return errors;
	}

	@Override
	public List<String> validatePassword(String password) {
		return validate(password, "password", passwordRules);
	}

	@Override
	public List<String> validateEmail(String email) {
		return validate(email, "email", emailRules);
	}

	@Override
	public List<String> validatePhone(String phone) {
		return validate(phone, "phone", phoneRules);
	}

	public List<String> validateNotEmptyField(Object fieldValue, String fieldName) {
		if (fieldValue instanceof String) {
			return validate((String) fieldValue, fieldName, generalRules);
		}
		if (fieldValue == null) {
			return Arrays.asList(String.format("Field %s should not be empty", fieldName));
		}
		return validate(fieldValue.toString(), fieldName, generalRules);
	}

	@Override
	public List<String> validateNif(String nif) {
		return validate(nif, "NIF", nifRules);
	}

}
