package com.demshin.medpro.dto;

public class ReviewDTO {
	Long appointmentId;
	int clinicScore;
	String clinicReviewText;
	int doctorScore;
	String doctorReviewText;
	String t;

	public int getClinicScore() {
		return clinicScore;
	}

	public void setClinicScore(int clinicScore) {
		this.clinicScore = clinicScore;
	}

	public String getClinicReviewText() {
		return clinicReviewText;
	}

	public void setClinicReviewText(String clinicReviewText) {
		this.clinicReviewText = clinicReviewText;
	}

	public int getDoctorScore() {
		return doctorScore;
	}

	public void setDoctorScore(int doctorScore) {
		this.doctorScore = doctorScore;
	}

	public String getDoctorReviewText() {
		return doctorReviewText;
	}

	public void setDoctorReviewText(String doctorReview) {
		this.doctorReviewText = doctorReview;
	}

	public Long getAppointmentId() {
		return appointmentId;
	}

	public void setAppointmentId(Long appointmentId) {
		this.appointmentId = appointmentId;
	}

	public String getT() {
		return t;
	}

	public void setT(String t) {
		this.t = t;
	}

}
