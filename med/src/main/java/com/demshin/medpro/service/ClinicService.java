package com.demshin.medpro.service;

import java.util.List;

import com.demshin.medpro.entities.Clinic;

public interface ClinicService {

	public void create(final Clinic clinic);

	public List<Clinic> getAll();

	public Clinic get(Long id);

	public boolean delete(Long id);

	public void edit(Clinic clinic);

	public List<Clinic> getClinicsByFilter(Long region_id, Long speciality_id);
}
