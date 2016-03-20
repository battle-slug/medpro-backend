package com.demshin.medpro.validators;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.demshin.medpro.rules.CommercialNameRule;
@Service
public class ClinicValidationServicImpl extends ValidationServiceImpl implements ClinicValidationService {
	@Resource
	List<CommercialNameRule> commercialNameRules;

	@Override
	public List<String> validateCommercialName(String name) {
		return validate(name, "CommercialName", commercialNameRules);
	}

}
