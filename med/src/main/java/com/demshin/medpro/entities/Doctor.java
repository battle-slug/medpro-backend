package com.demshin.medpro.entities;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

@Entity
@Table(name = "doctorDummy")
public class Doctor {

	@Id
	@Column(name = "doctor_id")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long doctor_id;

	@Column(name = "firstname", length = 50, nullable = false)
	private String firstName;

	@Column(name = "lastname", length = 50, nullable = false)
	private String lastName;

	@Column(name = "startedworking")
	private int startedWorking;

	@Column(name = "image")
	private String image;

	@Column(name = "rating")
	private Integer rating;

	@Column(name = "services")
	private String services;

	@Column(name = "courses")
	private String courses;

	@Column(name = "reviewsnumber")
	private Integer reviewsNumber;

	@Column(name = "description")
	private String description;
	
	@Column(name = "education")
	private String education;

	@Column(name = "kids")
	private boolean kids;

	@Column(name = "home")
	private boolean home;

	@Column(name = "price")
	private BigDecimal price;
	

	@Column(name = "doctorprofile_id")
	private Long doctorprofile_id;

	@Transient
	@JsonSerialize
	private List<Review> reviews = new ArrayList<>();

	@Column(name = "created", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP", insertable = false, updatable = false)
	@Temporal(TemporalType.TIMESTAMP)
	private Date created;

	@JoinTable(name = "doctor_speciality", joinColumns = @JoinColumn(name = "doctor_id"), inverseJoinColumns = @JoinColumn(name = "speciality_id"))
	@ManyToMany(fetch = FetchType.LAZY)
	@JsonIgnore
	private Set<Speciality> specialities;
	
	@Column(name="specialitiesInString")
	private String specialitiesInString;

	@OneToMany(fetch = FetchType.EAGER)
	@JoinColumn(name = "doctor_id")
	private Set<ClinicPrice> clinics = new HashSet<>();

//	@ManyToOne(fetch = FetchType.LAZY)
//	@JoinTable(name = "doctor_state", joinColumns = { @JoinColumn(name = "doctor_id") }, inverseJoinColumns = {
//			@JoinColumn(name = "state_id") })
//	private State state = new State();
	
	@Column(name = "state")
	private String state;

	@JoinTable(name = "doctor_region", joinColumns = @JoinColumn(name = "doctor_id") , inverseJoinColumns = @JoinColumn(name = "region_id") )
	@ManyToMany(fetch = FetchType.LAZY)
	private Set<Region> regions;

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

	public Long getDoctor_id() {
		return doctor_id;
	}

	public void setDoctor_id(Long doctor_id) {
		this.doctor_id = doctor_id;
	}

	public String getImage() {
		return image;
	}

	public void setImage(String image) {
		this.image = image;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public int getStartedWorking() {
		return startedWorking;
	}

	public void setStartedWorking(int startedWorking) {
		this.startedWorking = startedWorking;
	}

	public boolean isKids() {
		return kids;
	}

	public void setKids(boolean kids) {
		this.kids = kids;
	}

	public boolean isHome() {
		return home;
	}

	public void setHome(boolean home) {
		this.home = home;
	}

	public Date getCreated() {
		return created;
	}

	public void setCreated(Date created) {
		this.created = created;
	}

	// public Set<Clinic> getClinics() {
	// return clinics;
	// }
	//
	// public void setClinics(Set<Clinic> clinics) {
	// this.clinics = clinics;
	// }



	public Set<Region> getRegions() {
		return regions;
	}

	public void setRegions(Set<Region> regions) {
		this.regions = regions;
	}

	public String getServices() {
		return services;
	}

	public void setServices(String services) {
		this.services = services;
	}

	public String getCourses() {
		return courses;
	}

	public void setCourses(String courses) {
		this.courses = courses;
	}



	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public Integer getReviewsNumber() {
		return reviewsNumber;
	}

	public void setReviewsNumber(Integer reviewsNumber) {
		this.reviewsNumber = reviewsNumber;
	}

	public void setRating(Integer rating) {
		this.rating = rating;
	}

	public Integer getRating() {
		return rating;
	}

	public Set<ClinicPrice> getClinics() {
		return clinics;
	}

	public void setClinics(Set<ClinicPrice> clinics) {
		this.clinics = clinics;
	}

	public Doctor(List<Review> reviews, Set<Speciality> specialities, Set<ClinicPrice> clinics) {
		super();
		this.reviews = reviews;
		this.specialities = specialities;
		this.clinics = clinics;
	}

	public Doctor() {
		super();
		// TODO Auto-generated constructor stub
	}



	public String getSpecialitiesInString() {
		return specialitiesInString;
	}

	public void setSpecialitiesInString(String specialitiesInString) {
		this.specialitiesInString = specialitiesInString;
	}

	public Long getDoctorprofile_id() {
		return doctorprofile_id;
	}

	public void setDoctorprofile_id(Long doctorprofile_id) {
		this.doctorprofile_id = doctorprofile_id;
	}

	public String getEducation() {
		return education;
	}

	public void setEducation(String education) {
		this.education = education;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public List<Review> getReviews() {
		return reviews;
	}

	public void setReviews(List<Review> reviews) {
		this.reviews = reviews;
	}

	public Set<Speciality> getSpecialities() {
		return specialities;
	}

	public void setSpecialities(Set<Speciality> specialities) {
		this.specialities = specialities;
	}

}
