package com.demshin.medpro.service;

import com.demshin.medpro.entities.DoctorBase;

public interface DoctorBaseService {
	DoctorBase save(DoctorBase doctorBase);
	DoctorBase findById(Long doctorBase_id);
}
