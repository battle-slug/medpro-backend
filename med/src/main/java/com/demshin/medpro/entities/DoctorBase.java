package com.demshin.medpro.entities;

import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name = "doctor")
public class DoctorBase {

	@Id
	@Column(name = "doctor_id")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long doctor_id;

	@Column(name = "firstname", length = 50, nullable = false)
	private String firstName;
	
	@Column(name = "nif", length = 50, nullable = false)
	private String nif;

	@Column(name = "lastname", length = 50, nullable = false)
	private String lastName;
	@Column(name = "reviewsnumber", columnDefinition="INT(12) default '0'")
	private Integer reviewsNumber;
	@Column(name = "rating", columnDefinition="INT(2) default '0'")
	private Integer rating;

	@OneToMany(fetch = FetchType.LAZY, mappedBy="doctorBase")
//	@JoinColumn(name = "doctor_id")
	private Set<DoctorProfile> profiles;

	public DoctorBase() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getDoctor_id() {
		return doctor_id;
	}

	public void setDoctor_id(Long doctor_id) {
		this.doctor_id = doctor_id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public Integer getReviewsNumber() {
		return reviewsNumber;
	}

	public void setReviewsNumber(Integer reviewsNumber) {
		this.reviewsNumber = reviewsNumber;
	}

	public Integer getRating() {
		return rating;
	}

	public void setRating(Integer rating) {
		this.rating = rating;
	}

	public Set<DoctorProfile> getProfiles() {
		return profiles;
	}

	public void setProfiles(Set<DoctorProfile> profiles) {
		this.profiles = profiles;
	}

	public String getNif() {
		return nif;
	}

	public void setNif(String nif) {
		this.nif = nif;
	}
}
