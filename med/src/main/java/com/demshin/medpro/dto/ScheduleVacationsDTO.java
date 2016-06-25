package com.demshin.medpro.dto;

import java.util.ArrayList;
import java.util.List;

import com.demshin.medpro.entities.Schedule;
import com.demshin.medpro.entities.Vacation;

public class ScheduleVacationsDTO {
	List<Vacation> vacations = new ArrayList<>();
	Schedule schedule = new Schedule();

	public List<Vacation> getVacations() {
		return vacations;
	}

	public void setVacations(List<Vacation> vacations) {
		this.vacations = vacations;
	}

	public Schedule getSchedule() {
		return schedule;
	}

	public void setSchedule(Schedule schedule) {
		this.schedule = schedule;
	}

	public ScheduleVacationsDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

}
