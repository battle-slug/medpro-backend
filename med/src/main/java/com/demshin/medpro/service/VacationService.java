package com.demshin.medpro.service;

import java.util.Date;
import java.util.List;

import com.demshin.medpro.entities.Vacation;

public interface VacationService {
	public List<Vacation> getAllByDoctorProfileId(String doctorProfileId);

	public List<Vacation> getAllByDoctorProfileId(String doctorProfileId, Date startingDay, Date endingDay);

	public Vacation create(Vacation vacation);
}
