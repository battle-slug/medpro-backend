package com.demshin.medpro.entities;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.Table;

@Entity
@Table(name = "doctorwithprice")
public class DoctorPrice implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	@Column(name = "doctor_id")
	private Long doctor_id;
	@Id
	@Column(name = "clinic_id")
	private Long clinic_id;

	@Column(name = "firstname")
	private String firstName;

	@Column(name = "lastname")
	private String lastName;

	@Column(name = "startedworking")
	private int startedWorking;

	@Column(name = "image")
	private String image;

	@Column(name = "rating")
	private Integer rating;

	@Column(name = "services")
	private String services;

	@Column(name = "reviewsnumber")
	private Integer reviewsNumber;

	@Column(name = "description")
	private String description;

	@Column(name = "price")
	private BigDecimal price;

//	@JoinTable(name = "doctor_speciality", joinColumns = { @JoinColumn(table = "doctor_speciality", name = "doctor_id"),
//			@JoinColumn(table = "clinic_speciality", name = "clinic_id") })
//	@ManyToMany(fetch = FetchType.LAZY)
//	private Set<Speciality> specialities;

	public DoctorPrice() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getDoctor_id() {
		return doctor_id;
	}

	public void setDoctor_id(Long doctor_id) {
		this.doctor_id = doctor_id;
	}

	public Long getClinic_id() {
		return clinic_id;
	}

	public void setClinic_id(Long clinic_id) {
		this.clinic_id = clinic_id;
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

	public int getStartedWorking() {
		return startedWorking;
	}

	public void setStartedWorking(int startedWorking) {
		this.startedWorking = startedWorking;
	}

	public String getImage() {
		return image;
	}

	public void setImage(String image) {
		this.image = image;
	}

	public Integer getRating() {
		return rating;
	}

	public void setRating(Integer rating) {
		this.rating = rating;
	}

	public String getServices() {
		return services;
	}

	public void setServices(String services) {
		this.services = services;
	}

	public Integer getReviewsNumber() {
		return reviewsNumber;
	}

	public void setReviewsNumber(Integer reviewsNumber) {
		this.reviewsNumber = reviewsNumber;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

//	public Set<Speciality> getSpecialities() {
//		return specialities;
//	}
//
//	public void setSpecialities(Set<Speciality> specialities) {
//		this.specialities = specialities;
//	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}
