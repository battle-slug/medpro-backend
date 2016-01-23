package com.demshin.medpro.dto;

import java.math.BigDecimal;
import java.util.Date;

import com.demshin.medpro.entities.ClinicPrice;

public class DoctorSchedule {
	private Long doctor_id;
	private String firstName;
	private String lastName;
	private BigDecimal price;
	private ClinicPrice clinic;
	private Date freeDate;

	public DoctorSchedule() {
		super();
		// TODO Auto-generated constructor stub
	}

	public DoctorSchedule(Long doctor_id, String firstName, String lastName, BigDecimal price, ClinicPrice clinic,
			Date freeDate) {
		super();
		this.doctor_id = doctor_id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.price = price;
		this.clinic = clinic;
		this.freeDate = freeDate;
	}

	public Long getDoctor_id() {
		return doctor_id;
	}

	public void setDoctor_id(Long doctor_id) {
		this.doctor_id = doctor_id;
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

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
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
}
