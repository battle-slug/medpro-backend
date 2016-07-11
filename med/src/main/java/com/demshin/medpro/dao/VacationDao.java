package com.demshin.medpro.dao;

import java.util.Date;
import java.util.List;

import com.demshin.medpro.entities.Vacation;

public interface VacationDao {

	public Vacation create(Vacation vacation);

	public List<Vacation> getAllByDoctorProfileIdAndDates(Long doctorProfileId, Date startingDay, Date endingDay);
	
	public List<Vacation> getAllByDoctorProfileId(Long doctorProfileId);
}
