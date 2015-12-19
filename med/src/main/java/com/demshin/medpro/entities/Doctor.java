package com.demshin.medpro.entities;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Set;

import javax.persistence.CascadeType;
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

@Entity
@Table(name = "doctors")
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
	private int rating;

	@Column(name = "services")
	private String services;

	@Column(name = "courses")
	private String courses;

	@Column(name = "reviewsnumber")
	private int reviewsNumber;

	@Column(name = "price", precision = 12, scale = 2)
	private BigDecimal price;

	@Column(name = "description")
	private String description;

	@Column(name = "kids")
	private boolean kids;

	@Column(name = "home")
	private boolean home;

	// @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL,
	// orphanRemoval = true)
	// @JoinColumn(name = "doctor_id")
	// private List<Schedule> schedules;

	 @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL,
	 orphanRemoval = true)
	 @JoinColumn(name = "doctor_id")
	 private Set<Review> reviews;

	@Column(name = "created", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP", insertable = false, updatable = false)
	@Temporal(TemporalType.TIMESTAMP)
	private Date created;

	public int getRating() {
		return rating;
	}

	public void setRating(int rating) {
		this.rating = rating;
	}

	@JoinTable(name = "doctors_specialities", joinColumns = @JoinColumn(name = "doctor_id") , inverseJoinColumns = @JoinColumn(name = "specialities_id") )
	@ManyToMany(fetch = FetchType.EAGER)
	private Set<Speciality> specialities;

	@JoinTable(name = "doctors_clinics", joinColumns = @JoinColumn(name = "doctor_id") , inverseJoinColumns = @JoinColumn(name = "clinic_id") )
	@ManyToMany(fetch = FetchType.EAGER)
	private Set<Clinic> clinics;

	@JoinTable(name = "doctors_regions", joinColumns = @JoinColumn(name = "doctor_id") , inverseJoinColumns = @JoinColumn(name = "region_id") )
	@ManyToMany(fetch = FetchType.LAZY)
	private Set<Region> regions;

	// @JoinTable(name = "doctors_districts", joinColumns = @JoinColumn(name =
	// "doctor_id") , inverseJoinColumns = @JoinColumn(name = "district_id") )
	// @ManyToMany(fetch = FetchType.EAGER)
	// private List<District> districts;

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

	// public List<Clinic> getClinics() {
	// return clinics;
	// }
	//
	// public void setClinics(List<Clinic> clinics) {
	// this.clinics = clinics;
	// }

	// public List<District> getDistricts() {
	// return districts;
	// }
	//
	// public void setDistricts(List<District> districts) {
	// this.districts = districts;
	// }

	public String getImage() {
		return image;
	}

	public void setImage(String image) {
		this.image = image;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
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

	// public List<Schedule> getSchedules() {
	// return schedules;
	// }
	//
	// public void setSchedules(List<Schedule> schedules) {
	// this.schedules = schedules;
	// }

	public Date getCreated() {
		return created;
	}

	public void setCreated(Date created) {
		this.created = created;
	}

	public int getReviewsNumber() {
		return reviewsNumber;
	}

	public void setReviewsNumber(int reviewsNumber) {
		this.reviewsNumber = reviewsNumber;
	}

	public Set<Clinic> getClinics() {
		return clinics;
	}

	public void setClinics(Set<Clinic> clinics) {
		this.clinics = clinics;
	}

	public Set<Speciality> getSpecialities() {
		return specialities;
	}

	public void setSpecialities(Set<Speciality> specialities) {
		this.specialities = specialities;
	}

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

	public Set<Review> getReviews() {
		return reviews;
	}

	public void setReviews(Set<Review> reviews) {
		this.reviews = reviews;
	}

}
