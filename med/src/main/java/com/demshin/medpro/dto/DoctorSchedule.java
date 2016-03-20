package com.demshin.medpro.dto;

import java.util.Date;

import com.demshin.medpro.entities.ClinicPrice;

public class DoctorSchedule {
	private DoctorShort doctor;
	private ClinicPrice clinic;
	private Date freeDate;
	private Date endDate;
	private String specialityName;

	public DoctorSchedule() {
		super();
		// TODO Auto-generated constructor stub
	}

	public DoctorShort getDoctor() {
		return doctor;
	}

	public void setDoctor(DoctorShort doctor) {
		this.doctor = doctor;
	}

	public ClinicPrice getClinic() {
		return clinic;
	}

	public void setClinic(ClinicPrice clinic) {
		this.clinic = clinic;
	}

	public Date getFreeDate() {
		return freeDate;
	}

	public void setFreeDate(Date freeDate) {
		this.freeDate = freeDate;
	}

	public String getSpecialityName() {
		return specialityName;
	}

	public void setSpecialityName(String specialityName) {
		this.specialityName = specialityName;
	}

	public Date getEndDate() {
		return endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public DoctorSchedule(DoctorShort doctor, ClinicPrice clinic, Date freeDate, Date endDate, String specialityName) {
		super();
		this.doctor = doctor;
		this.clinic = clinic;
		this.freeDate = freeDate;
		this.endDate = endDate;
		this.specialityName = specialityName;
	}

}