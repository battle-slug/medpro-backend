package com.demshin.medpro.dto;

import java.util.Date;
import java.util.List;

import com.demshin.medpro.entities.Day;
import com.demshin.medpro.util.DateDeserializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

public class AppointmentDTO {
	@JsonDeserialize(using = DateDeserializer.class)
	private Date startTime;
	@JsonDeserialize(using = DateDeserializer.class)
	private Date endTime;
	@JsonDeserialize(using = DateDeserializer.class)
	private Date birthDate;
	private Boolean firstConsultation;
	private Boolean occuredByClinic;
	private Long doctorprofile_id;
	private Long appointment_id;
	private String comments;
	private String patientName;
	private String patientAddress;
	private String insuranceNumber;
	private String patientPhone;
	private String patientEmail;
	private Long insuranceCompanyId;
	private Date created;
	private Boolean processed;
	private Boolean confirmed;
	private List<Day> currentCalendar;
	
	public AppointmentDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((appointment_id == null) ? 0 : appointment_id.hashCode());
		result = prime * result + ((birthDate == null) ? 0 : birthDate.hashCode());
		result = prime * result + ((patientName == null) ? 0 : patientName.hashCode());

		return result;
	}

	public Date getStartTime() {
		return startTime;
	}

	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}

	public Date getEndTime() {
		return endTime;
	}

	public void setEndTime(Date endTime) {
		this.endTime = endTime;
	}

	public Boolean getFirstConsultation() {
		return firstConsultation;
	}

	public void setFirstConsultation(Boolean firstConsultation) {
		this.firstConsultation = firstConsultation;
	}

	public Boolean getOccuredByClinic() {
		return occuredByClinic;
	}

	public void setOccuredByClinic(Boolean occuredByClinic) {
		this.occuredByClinic = occuredByClinic;
	}

	public Long getDoctorprofile_id() {
		return doctorprofile_id;
	}

	public void setDoctorprofile_id(Long doctorprofile_id) {
		this.doctorprofile_id = doctorprofile_id;
	}

	public Long getAppointment_id() {
		return appointment_id;
	}

	public void setAppointment_id(Long appointment_id) {
		this.appointment_id = appointment_id;
	}

	public String getPatientName() {
		return patientName;
	}

	public void setPatientName(String patientName) {
		this.patientName = patientName;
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

	public String getPatientPhone() {
		return patientPhone;
	}

	public void setPatientPhone(String patientPhone) {
		this.patientPhone = patientPhone;
	}

	public String getPatientEmail() {
		return patientEmail;
	}

	public void setPatientEmail(String patientEmail) {
		this.patientEmail = patientEmail;
	}

	public Long getInsuranceCompanyId() {
		return insuranceCompanyId;
	}

	public void setInsuranceCompanyId(Long insuranceCompanyId) {
		this.insuranceCompanyId = insuranceCompanyId;
	}

	public Date getBirthDate() {
		return birthDate;
	}

	public void setBirthDate(Date birthDate) {
		this.birthDate = birthDate;
	}

	public Date getCreated() {
		return created;
	}

	public void setCreated(Date created) {
		this.created = created;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public Boolean getProcessed() {
		return processed;
	}

	public void setProcessed(Boolean processed) {
		this.processed = processed;
	}

	public Boolean getConfirmed() {
		return confirmed;
	}

	public void setConfirmed(Boolean confirmed) {
		this.confirmed = confirmed;
	}

	public List<Day> getCurrentCalendar() {
		return currentCalendar;
	}

	public void setCurrentCalendar(List<Day> currentCalendar) {
		this.currentCalendar = currentCalendar;
	}

}
