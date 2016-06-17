package com.demshin.medpro.entities;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "review")
public class Review {
	@Id
	@Column(name = "review_id")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long review_id;

	@Column(name = "score_atent")
	private int scoreAtent;

	@Column(name = "score_price")
	private int scorePrice;

	@Column(name = "score_prof")
	private int scoreProf;

	@Column(name = "review_text")
	private String reviewText;

	@Column(name = "author_name")
	private String authorName;

	@Column(name = "author_phone")
	private String authorPhone;

	@Column(name = "author_email")
	private String authorEmail;

	@ManyToOne
	private DoctorProfile doctorProfile;

	@ManyToOne
	private Clinic clinic;

	@Column(name = "doctorProfile_doctorprofile_id", insertable = false, updatable = false)
	private Long doctorProfileId;

	@Column(name = "clinic_clinic_id", insertable = false, updatable = false)
	private Long clinicId;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "patient_id")
	private Patient patient;

	public Review() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getReview_id() {
		return review_id;
	}

	public void setReview_id(Long review_id) {
		this.review_id = review_id;
	}

	public int getScoreAtent() {
		return scoreAtent;
	}

	public void setScoreAtent(int scoreAtent) {
		this.scoreAtent = scoreAtent;
	}

	public int getScorePrice() {
		return scorePrice;
	}

	public void setScorePrice(int scorePrice) {
		this.scorePrice = scorePrice;
	}

	public int getScoreProf() {
		return scoreProf;
	}

	public void setScoreProf(int scoreProf) {
		this.scoreProf = scoreProf;
	}

	public String getReviewText() {
		return reviewText;
	}

	public void setReviewText(String reviewText) {
		this.reviewText = reviewText;
	}

	public String getAuthorName() {
		return authorName;
	}

	public void setAuthorName(String authorName) {
		this.authorName = authorName;
	}

	public String getAuthorPhone() {
		return authorPhone;
	}

	public void setAuthorPhone(String authorPhone) {
		this.authorPhone = authorPhone;
	}

	public String getAuthorEmail() {
		return authorEmail;
	}

	public void setAuthorEmail(String authorEmail) {
		this.authorEmail = authorEmail;
	}

	public Patient getPatient() {
		return patient;
	}

	public void setPatient(Patient patient) {
		this.patient = patient;
	}

	public DoctorProfile getDoctorProfile() {
		return doctorProfile;
	}

	public void setDoctorProfile(DoctorProfile doctorProfile) {
		this.doctorProfile = doctorProfile;
	}

	public Clinic getClinic() {
		return clinic;
	}

	public void setClinic(Clinic clinic) {
		this.clinic = clinic;
	}

	public Long getDoctorProfileId() {
		return doctorProfileId;
	}

	public void setDoctorProfileId(Long doctorProfileId) {
		this.doctorProfileId = doctorProfileId;
	}

	public Long getClinicId() {
		return clinicId;
	}

	public void setClinicId(Long clinicId) {
		this.clinicId = clinicId;
	}

}
