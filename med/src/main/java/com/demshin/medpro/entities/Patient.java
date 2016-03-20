package com.demshin.medpro.entities;

import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import com.demshin.medpro.util.DateDeserializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

@Entity
@Table(name = "patient")
public class Patient {

	@Id
	@Column(name = "patient_id")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long patient_id;
	@Column(name = "patientemail")
	private String patientEmail;
	@Column(name = "patientname")
	private String patientName;
	@Column(name = "patientphone")
	private String patientPhone;
	@Column(name = "patientaddress")
	private String patientAddress;
	@Column(name = "insurancenumber")
	private String insuranceNumber;
	@Column(name = "birthdate")
	@JsonDeserialize(using = DateDeserializer.class)
	private Date birthDate;

	@OneToMany(fetch = FetchType.LAZY, mappedBy = "patient")
	private List<Appointment> appointments;

	@OneToMany(fetch = FetchType.LAZY, mappedBy = "patient")
	private List<Review> reviews;

	public Patient() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getPatient_id() {
		return patient_id;
	}

	public void setPatient_id(Long patient_id) {
		this.patient_id = patient_id;
	}

	public String getPatientEmail() {
		return patientEmail;
	}

	public void setPatientEmail(String patientEmail) {
		this.patientEmail = patientEmail;
	}

	public String getPatientName() {
		return patientName;
	}

	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}

	public String getPatientPhone() {
		return patientPhone;
	}

	public void setPatientPhone(String patientPhone) {
		this.patientPhone = patientPhone;
	}

	public String getPatientAddress() {
		return patientAddress;
	}

	public void setPatientAddress(String patientAddress) {
		this.patientAddress = patientAddress;
	}

	public String getInsuranceNumber() {
		return insuranceNumber;
	}

	public void setInsuranceNumber(String insuranceNumber) {
		this.insuranceNumber = insuranceNumber;
	}

	public List<Appointment> getAppointments() {
		return appointments;
	}

	public void setAppointments(List<Appointment> appointments) {
		this.appointments = appointments;
	}

	public List<Review> getReviews() {
		return reviews;
	}

	public void setReviews(List<Review> reviews) {
		this.reviews = reviews;
	}

	@Override
	public String toString() {
		return "Patient [patient_id=" + patient_id + ", patientEmail=" + patientEmail + ", patientName=" + patientName
				+ ", patientPhone=" + patientPhone + ", patientAddress=" + patientAddress + ", insuranceNumber="
				+ insuranceNumber + ", birthDate=" + birthDate + "]";
	}

}
