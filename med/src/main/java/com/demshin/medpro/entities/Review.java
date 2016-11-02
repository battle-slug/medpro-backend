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

	@Column(name = "score")
	private int score;

	@Column(name = "created", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP", insertable = false, updatable = false)
	@Temporal(TemporalType.TIMESTAMP)
	@JsonDeserialize(using = DateDeserializer.class)
	private Date created;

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

}
