package com.demshin.medpro.entities;

import java.util.Date;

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
@Table(name = "review")
public class Review {
	@Id
	@Column(name = "review_id")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long review_id;

	// This field is not supposed to be used except for the transfering to the
	// frontend. It represent the appointment ID with which the review is
	// associated and used for fetching joint
	// clinic-doctor review pair.
	@Column(name = "id", insertable = false, updatable = false)
	private Long id;

	// This field is not supposed to be used except for the transfering to the
	// frontend. It represent the doctor's nameh with which the review is
	// associated and used for fetching joint
	// clinic-doctor review pair.
	@Column(name = "doctorName")
	private String doctorName;

	@Column(name = "score")
	private int score;

	@Column(name = "reported")
	private Boolean reported;

	@Column(name = "clinic_id", insertable = false, updatable = false)
	private Long clinicId;

	@Column(name = "doctorprofile_id", insertable = false, updatable = false)
	private Long doctorProfileId;

	@Column(name = "created", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP", insertable = false, updatable = false)
	@Temporal(TemporalType.TIMESTAMP)
	@JsonDeserialize(using = DateDeserializer.class)
	private Date created;

	@Column(name = "review_text")
	private String reviewText;

	@Column(name = "author_name")
	private String authorName;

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

	public Patient getPatient() {
		return patient;
	}

	public void setPatient(Patient patient) {
		this.patient = patient;
	}

	public int getScore() {
		return score;
	}

	public void setScore(int score) {
		this.score = score;
	}

	public Date getCreated() {
		return created;
	}

	public void setCreated(Date created) {
		this.created = created;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getClinicId() {
		return clinicId;
	}

	public void setClinicId(Long clinicId) {
		this.clinicId = clinicId;
	}

	public Long getDoctorProfileId() {
		return doctorProfileId;
	}

	public void setDoctorProfileId(Long doctorProfileId) {
		this.doctorProfileId = doctorProfileId;
	}

	public String getDoctorName() {
		return doctorName;
	}

	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}

	public Boolean getReported() {
		return reported;
	}

	public void setReported(Boolean reported) {
		this.reported = reported;
	}

}
