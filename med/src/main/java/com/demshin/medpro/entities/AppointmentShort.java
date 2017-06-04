package com.demshin.medpro.entities;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "appointmentShort")
public class AppointmentShort {
	@Id
	@Column(name = "id", insertable = false, updatable = false)
	private Long id;

	@Column(name = "starttime", insertable = false, updatable = false, nullable = false)
	private Date startTime;

	@Column(name = "doctorname", insertable = false, updatable = false)
	private String doctorName;

	@Column(name = "doctorprofile_id", insertable = false, updatable = false)
	private Long doctorProfileId;

	@Column(name = "patientname", insertable = false, updatable = false)
	private String patientName;

	@Column(name = "patientPhone", insertable = false, updatable = false)
	private String patientPhone;

	@Column(name = "patientEmail", insertable = false, updatable = false)
	private String patientEmail;

	@Column(name = "state", insertable = false, updatable = false)
	private String state;

	@Column(name = "past", insertable = false, updatable = false)
	private Boolean past;

	public AppointmentShort() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Date getStartTime() {
		return startTime;
	}

	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}

	public String getDoctorName() {
		return doctorName;
	}

	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}

	public Long getDoctorProfileId() {
		return doctorProfileId;
	}

	public void setDoctorProfileId(Long doctorProfileId) {
		this.doctorProfileId = doctorProfileId;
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

	public String getPatientEmail() {
		return patientEmail;
	}

	public void setPatientEmail(String patientEmail) {
		this.patientEmail = patientEmail;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}


	public Boolean getPast() {
		return past;
	}

	public void setPast(Boolean past) {
		this.past = past;
	}

}
