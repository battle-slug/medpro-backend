package com.demshin.medpro.dto;

import java.util.List;

import com.demshin.medpro.entities.DayEnriched;
import com.demshin.medpro.entities.DoctorProfile;
import com.demshin.medpro.entities.Schedule;

public class DoctorProfileDTO extends DoctorProfile {

	private Schedule schedule;

	private Long clinic_id;

	private Long doctor_id;

	private String firstName;

	private String lastName;

	private String nif;

	private String stateName;

	private String name;

	private String imageBase64;

	private Long region_id;

	private List<DayEnriched> allIntervals;

	public DoctorProfileDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Schedule getSchedule() {
		return schedule;
	}

	public void setSchedule(Schedule schedule) {
		this.schedule = schedule;
	}

	public Long getClinic_id() {
		return clinic_id;
	}

	public void setClinic_id(Long clinic_id) {
		this.clinic_id = clinic_id;
	}

	public Long getDoctor_id() {
		return doctor_id;
	}

	public void setDoctor_id(Long doctor_id) {
		this.doctor_id = doctor_id;
	}

	public String getStateName() {
		return stateName;
	}

	public void setStateName(String stateName) {
		this.stateName = stateName;
	}

	public Long getRegion_id() {
		return region_id;
	}

	public void setRegion_id(Long region_id) {
		this.region_id = region_id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}



	public String getNif() {
		return nif;
	}

	public void setNif(String nif) {
		this.nif = nif;
	}

	public List<DayEnriched> getAllIntervals() {
		return allIntervals;
	}

	public void setAllIntervals(List<DayEnriched> allIntervals) {
		this.allIntervals = allIntervals;
	}

	public String getImageBase64() {
		return imageBase64;
	}

	public void setImageBase64(String imageBase64) {
		this.imageBase64 = imageBase64;
	}

}
