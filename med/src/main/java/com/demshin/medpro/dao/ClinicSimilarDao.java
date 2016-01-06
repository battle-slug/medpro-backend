package com.demshin.medpro.dao;

import java.util.List;

import com.demshin.medpro.entities.Clinic;
import com.demshin.medpro.entities.ClinicSimilar;

public interface ClinicSimilarDao {
	public List<ClinicSimilar> getAlike(Clinic clinic);
}
