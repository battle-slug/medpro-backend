package com.demshin.medpro.dto;

import com.demshin.medpro.entities.Review;

public class ClinicDoctorReviewPair {

	// This is appointment id with which this doctor-clinic review pair is
	// associated.
	private long id;

	private Review clinicReview;
	private Review doctorReview;

	public ClinicDoctorReviewPair() {

	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public Review getClinicReview() {
		return clinicReview;
	}

	public void setClinicReview(Review clinicReview) {
		this.clinicReview = clinicReview;
	}

	public Review getDoctorReview() {
		return doctorReview;
	}

	public void setDoctorReview(Review doctorReview) {
		this.doctorReview = doctorReview;
	}
}
