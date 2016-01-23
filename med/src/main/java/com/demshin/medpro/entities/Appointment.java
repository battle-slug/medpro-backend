package com.demshin.medpro.entities;

import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "appointment")
public class Appointment {
	@Id
	@Column(name = "appointment_id")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long appointment_id;

	@Column(name = "created", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP", insertable = false, updatable = false)
	@Temporal(TemporalType.TIMESTAMP)
	private Date created;
	@Column(name = "starttime", nullable=false)
	@Temporal(TemporalType.TIMESTAMP)
	private Date startTime;
	@Column(name = "endtime", nullable=false)
	@Temporal(TemporalType.TIMESTAMP)
	private Date endTime;

	@Column(name = "firstconsultation", nullable=false, columnDefinition="boolean default true")
	private Boolean firstConsultation;
	
	@Column(name = "processed", columnDefinition="boolean default false")
	private Boolean processed;
	@Column(name = "confirmed", columnDefinition="boolean default false")
	private Boolean confirmed;
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "canceltime", nullable=true)
	private Date cancelTime;
	@Column(name = "cancelledbypatient", nullable=true)
	private Boolean cancelledByPatient;

	@Column(name = "occuredbyclinic", nullable=true)
	private Boolean occuredByClinic;

	@Column(name = "occuredbypatient", nullable=true)
	private Boolean occuredByPatient;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "clinic_id")
	private Clinic clinic;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "doctor_id")
	private Doctor doctor;

	@ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
	@JoinColumn(name = "patient_id")
	private Patient patient;
	
	

	public Appointment() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getAppointment_id() {
		return appointment_id;
	}

	public void setAppointment_id(Long appointment_id) {
		this.appointment_id = appointment_id;
	}

	public Date getCreated() {
		return created;
	}

	public void setCreated(Date created) {
		this.created = created;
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

	public boolean isProcessed() {
		return processed;
	}

	public void setProcessed(boolean processed) {
		this.processed = processed;
	}

	public boolean isConfirmed() {
		return confirmed;
	}

	public void setConfirmed(boolean confirmed) {
		this.confirmed = confirmed;
	}

	public Date getCancelTime() {
		return cancelTime;
	}

	public void setCancelTime(Date cancelTime) {
		this.cancelTime = cancelTime;
	}

	public boolean isCancelledByPatient() {
		return cancelledByPatient;
	}

	public void setCancelledByPatient(boolean cancelledByPatient) {
		this.cancelledByPatient = cancelledByPatient;
	}

	public boolean isOccuredByClinic() {
		return occuredByClinic;
	}

	public void setOccuredByClinic(boolean occuredByClinic) {
		this.occuredByClinic = occuredByClinic;
	}

	public boolean isOccuredByPatient() {
		return occuredByPatient;
	}

	public void setOccuredByPatient(boolean occuredByPatient) {
		this.occuredByPatient = occuredByPatient;
	}

	public Clinic getClinic() {
		return clinic;
	}

	public void setClinic(Clinic clinic) {
		this.clinic = clinic;
	}

	public Doctor getDoctor() {
		return doctor;
	}

	public void setDoctor(Doctor doctor) {
		this.doctor = doctor;
	}

	public Patient getPatient() {
		return patient;
	}

	public void setPatient(Patient patient) {
		this.patient = patient;
	}

}
