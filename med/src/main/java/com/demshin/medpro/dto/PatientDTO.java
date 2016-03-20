package com.demshin.medpro.dto;

import java.util.Date;

import com.demshin.medpro.util.DateDeserializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

public class PatientDTO {

	private String patientEmail;
	private String patientName;
	private String patientPhone;
	private String patientAddress;
	private String insuranceNumber;
	@JsonDeserialize(using = DateDeserializer.class)
	private Date birthDate;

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

	public PatientDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "PatientDTO [patientEmail=" + patientEmail + ", patientName=" + patientName + ", patientPhone="
				+ patientPhone + ", patientAddress=" + patientAddress + ", insuranceNumber=" + insuranceNumber
				+ ", birthDate=" + birthDate + "]";
	}

	public Date getBirthDate() {
		return birthDate;
	}

	public void setBirthDate(Date birthDate) {
		this.birthDate = birthDate;
	}

}
