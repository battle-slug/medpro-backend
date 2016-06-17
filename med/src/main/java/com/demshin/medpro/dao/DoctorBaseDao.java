package com.demshin.medpro.dao;

import com.demshin.medpro.entities.DoctorBase;
import com.demshin.medpro.exception.IllegalDataException;

public interface DoctorBaseDao {
	DoctorBase save(DoctorBase doctorBase) throws IllegalDataException;
	DoctorBase findById(Long doctorBase_id);
}
