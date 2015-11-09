package com.demshin.medpro.entities;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.Table;
import javax.persistence.Transient;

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

	@Column(name = "reviews")
	private int reviews;

	@Column(name = "price", precision = 12, scale = 2)
	private BigDecimal price;

	@Column(name = "description")
	private String description;
	
	@Column(name = "children")
	private boolean children;
	
	@Column(name = "home")
	private boolean home;

	@Column(name = "timestamp")
	private Timestamp timestamp;

	// @OneToMany(fetch=FetchType.EAGER, cascade = CascadeType.ALL,
	// orphanRemoval=true)
	// @JoinTable( name="doctors_ratings",
	// joinColumns=@JoinColumn(name="doctor_id"),
	// inverseJoinColumns=@JoinColumn(name="rating_id"))
	// private List<Rating> ratings;

	public int getRating() {
		return rating;
	}

	public void setRating(int rating) {
		this.rating = rating;
	}

	@JoinTable(name = "doctors_specialities", joinColumns = @JoinColumn(name = "doctor_id") , inverseJoinColumns = @JoinColumn(name = "specialities_id") )
	@ManyToMany(fetch = FetchType.EAGER)
	private List<Speciality> specialities;

	@JoinTable(name = "doctors_clinics", joinColumns = @JoinColumn(name = "doctor_id") , inverseJoinColumns = @JoinColumn(name = "clinic_id") )
	@ManyToMany(fetch = FetchType.EAGER)
	private List<Clinic> clinics;

	@JoinTable(name = "doctors_regions", joinColumns = @JoinColumn(name = "doctor_id") , inverseJoinColumns = @JoinColumn(name = "region_id") )
	@ManyToMany(fetch = FetchType.LAZY)
	private List<Region> regions;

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

	public List<Speciality> getSpecialities() {
		return specialities;
	}

	public void setSpecialities(List<Speciality> specialities) {
		this.specialities = specialities;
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

	public List<Region> getRegions() {
		return regions;
	}

	public void setRegions(List<Region> regions) {
		this.regions = regions;
	}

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

	public int getReviews() {
		return reviews;
	}

	public void setReviews(int reviews) {
		this.reviews = reviews;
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

	public Timestamp getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	public List<Clinic> getClinics() {
		return clinics;
	}

	public void setClinics(List<Clinic> clinics) {
		this.clinics = clinics;
	}

	public boolean isChildren() {
		return children;
	}

	public void setChildren(boolean children) {
		this.children = children;
	}

	public boolean isHome() {
		return home;
	}

	public void setHome(boolean home) {
		this.home = home;
	}

	// public List<Rating> getRatings() {
	// return ratings;
	// }
	//
	// public void setRatings(List<Rating> ratings) {
	// this.ratings = ratings;
	// }
}
