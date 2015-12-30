package com.demshin.medpro.dao;

import java.util.List;

import com.demshin.medpro.entities.Doctor;
import com.demshin.medpro.entities.DoctorSimilar;

public interface DoctorSimilarDao {
	public List<DoctorSimilar> getAlike(Doctor doctor);
}
