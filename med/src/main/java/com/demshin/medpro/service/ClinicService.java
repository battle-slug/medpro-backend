package com.demshin.medpro.service;

import java.util.Map;

import com.demshin.medpro.entities.Clinic;
import com.demshin.medpro.entities.Results;

public interface ClinicService {
	public Clinic create(final Clinic clinic);

	public Clinic get(Long id);

	public boolean delete(Long id);

	public Clinic edit(Clinic clinic);

	public Results getClinicsByFilter(Map params, Long speciality_id, Long region_id, int pageNumber, String order);
}
