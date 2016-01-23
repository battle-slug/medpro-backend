package com.demshin.medpro.dao;

import java.util.Date;
import java.util.List;

import com.demshin.medpro.entities.Vacation;

public interface VacationDao {

	public Vacation create(Vacation vacation);

	public List<Vacation> getAllByDoctorAndClinic(Long doctor_id, Long clinic_id, Date startingDay, Date endingDay);
}
