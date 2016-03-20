package com.demshin.medpro.validators;

import java.util.List;

public interface ClinicValidationService extends ValidationService {

	public List<String> validateCommercialName(String name);
}
