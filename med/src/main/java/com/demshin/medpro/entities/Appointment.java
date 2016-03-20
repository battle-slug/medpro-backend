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

import com.demshin.medpro.util.DateDeserializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

@Entity
@Table(name = "appointment")
public class Appointment {
	@Id
	@Column(name = "appointment_id")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long appointment_id;

	@Column(name = "created", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP", insertable = false, updatable = false)
	@Temporal(TemporalType.TIMESTAMP)
	@JsonDeserialize(using = DateDeserializer.class)
	private Date created;
	@Column(name = "starttime", nullable = false)
	@Temporal(TemporalType.TIMESTAMP)
	@JsonDeserialize(using = DateDeserializer.class)
	private Date startTime;
	@Column(name = "endtime", nullable = false)
	@Temporal(TemporalType.TIMESTAMP)
	@JsonDeserialize(using = DateDeserializer.class)
	private Date endTime;

	@Column(name = "firstconsultation", nullable = false, columnDefinition = "boolean default true")
	private Boolean firstConsultation;
	@Column(name = "obcervacoes")
	private String obcervacoes;
	@Column(name = "processed", columnDefinition = "boolean default false")
	private Boolean processed;
	@Column(name = "confirmed", columnDefinition = "boolean default false")
	private Boolean confirmed;
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "canceltime", nullable = true)
	@JsonDeserialize(using = DateDeserializer.class)
	private Date cancelTime;
	@Column(name = "cancelledbypatient", nullable = true)
	private Boolean cancelledByPatient;

	@Column(name = "occuredbyclinic", nullable = true)
	private Boolean occuredByClinic;

	@Column(name = "occuredbypatient", nullable = true)
	private Boolean occuredByPatient;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "clinic_id")
	private Clinic clinic;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "doctor_id")
	private Doctor doctor;

	@Column(name = "clinic_id", insertable = false, updatable = false)
	private Long clinic_id;

	@Column(name = "doctor_id", insertable = false, updatable = false)
	private Long doctor_id;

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

	public Boolean getFirstConsultation() {
		return firstConsultation;
	}

	public void setFirstConsultation(Boolean firstConsultation) {
		this.firstConsultation = firstConsultation;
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

	public Date getCancelTime() {
		return cancelTime;
	}

	public void setCancelTime(Date cancelTime) {
		this.cancelTime = cancelTime;
	}

	public Boolean getCancelledByPatient() {
		return cancelledByPatient;
	}

	public void setCancelledByPatient(Boolean cancelledByPatient) {
		this.cancelledByPatient = cancelledByPatient;
	}

	public Boolean getOccuredByClinic() {
		return occuredByClinic;
	}

	public void setOccuredByClinic(Boolean occuredByClinic) {
		this.occuredByClinic = occuredByClinic;
	}

	public Boolean getOccuredByPatient() {
		return occuredByPatient;
	}

	public void setOccuredByPatient(Boolean occuredByPatient) {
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

	public String getObcervacoes() {
		return obcervacoes;
	}

	public void setObcervacoes(String obcervacoes) {
		this.obcervacoes = obcervacoes;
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

	@Override
	public String toString() {
		return "Appointment [appointment_id=" + appointment_id + ", created=" + created + ", startTime=" + startTime
				+ ", endTime=" + endTime + ", firstConsultation=" + firstConsultation + ", obcervacoes=" + obcervacoes
				+ ", processed=" + processed + ", confirmed=" + confirmed + ", cancelTime=" + cancelTime
				+ ", cancelledByPatient=" + cancelledByPatient + ", occuredByClinic=" + occuredByClinic
				+ ", occuredByPatient=" + occuredByPatient + ", clinic=" + clinic + ", doctor=" + doctor
				+ ", clinic_id=" + clinic_id + ", doctor_id=" + doctor_id + ", patient=" + patient + "]";
	}

}
