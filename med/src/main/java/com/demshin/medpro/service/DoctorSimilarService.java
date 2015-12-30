package com.demshin.medpro.service;

import java.util.List;

import com.demshin.medpro.entities.Doctor;
import com.demshin.medpro.entities.DoctorSimilar;

public interface DoctorSimilarService {
	public List<DoctorSimilar> getAlike(Doctor doctor);
}
