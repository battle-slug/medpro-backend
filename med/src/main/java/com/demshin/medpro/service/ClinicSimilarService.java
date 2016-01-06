package com.demshin.medpro.service;

import java.util.List;

import com.demshin.medpro.entities.Clinic;
import com.demshin.medpro.entities.ClinicSimilar;

public interface ClinicSimilarService {
public List<ClinicSimilar> getAlike(Clinic clinic);
}
