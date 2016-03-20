package com.demshin.medpro.dto;

import java.util.Date;

import com.demshin.medpro.entities.Patient;
import com.demshin.medpro.util.DateDeserializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

public class AppointmentDTO {
	@JsonDeserialize(using = DateDeserializer.class)
	private Date startTime;
	@JsonDeserialize(using = DateDeserializer.class)
	private Date endTime;
	private Boolean firstConsultation;
	private Long clinic_id;
	private Long doctor_id;
	private String obcervacoes;
	private Patient patient;

	public AppointmentDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Boolean getFirstConsultation() {
		return firstConsultation;
	}

	public void setFirstConsultation(Boolean firstConsultation) {
		this.firstConsultation = firstConsultation;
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

	public String getObcervacoes() {
		return obcervacoes;
	}

	public void setObcervacoes(String obcervacoes) {
		this.obcervacoes = obcervacoes;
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

	@Override
	public String toString() {
		return "AppointmentDTO [startTime=" + startTime + ", endTime=" + endTime + ", firstConsultation="
				+ firstConsultation + ", clinic_id=" + clinic_id + ", doctor_id=" + doctor_id + ", obcervacoes="
				+ obcervacoes + ", patient=" + patient + "]";
	}

	public Patient getPatient() {
		return patient;
	}

	public void setPatient(Patient patient) {
		this.patient = patient;
	}

}
