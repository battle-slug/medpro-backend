package com.demshin.medpro.entities;

public class Appointment {
	private Long appointment_id;
	private Clinic clinic;
	private Doctor doctor;
	private String patientEmail;
	private String patientName;
	private String patientPhone;
	private Rating rating;
	private boolean processed;
	private boolean confirmed;
	private boolean occuredByClinic;
	private boolean occuredByPatient;

	public Appointment() {
		super();
		// TODO Auto-generated constructor stub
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

	public Rating getRating() {
		return rating;
	}

	public void setRating(Rating rating) {
		this.rating = rating;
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

	public boolean isConfirmed() {
		return confirmed;
	}

	public void setConfirmed(boolean confirmed) {
		this.confirmed = confirmed;
	}

	public boolean isOccuredByClinic() {
		return occuredByClinic;
	}

	public void setOccuredByClinic(boolean occured) {
		this.occuredByClinic = occured;
	}

	public boolean isProcessed() {
		return processed;
	}

	public void setProcessed(boolean processed) {
		this.processed = processed;
	}

	public boolean isOccuredByPatient() {
		return occuredByPatient;
	}

	public void setOccuredByPatient(boolean occuredByPatient) {
		this.occuredByPatient = occuredByPatient;
	}

	public String getPatientPhone() {
		return patientPhone;
	}

	public void setPatientPhone(String patientPhone) {
		this.patientPhone = patientPhone;
	}

	public Long getAppointment_id() {
		return appointment_id;
	}

	public void setAppointment_id(Long appointment_id) {
		this.appointment_id = appointment_id;
	}

}
