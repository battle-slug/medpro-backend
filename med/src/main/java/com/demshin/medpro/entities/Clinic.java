package com.demshin.medpro.entities;

import java.util.Date;
import java.util.List;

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
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import com.fasterxml.jackson.annotation.JsonInclude;

@Entity
@Table(name = "clinics")
public class Clinic {

	// TODO make parent class for Clinic and Doctor

	@Id
	@Column(name = "clinic_id")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long clinic_id;

	@Column(name = "commercial_name")
	private String commercial_name;

	@Column(name = "address")
	private String address;

	@Column(name = "gps_coord")
	private String gps_coord;

	@Column(name = "image")
	private String image;

	@Column(name = "rating")
	private int rating;

	@Column(name = "reviewsnumber")
	private int reviewsNumber;

	@Column(name = "map")
	private String map;

	@Transient
	private String distanceWalk;

	@Transient
	private String distanceCar;

	@Column(name = "network")
	private boolean network;

	@Column(name = "description")
	private String description;

	@Column(name = "schedule")
	private String schedule;
	
	@Column(name = "created", columnDefinition="TIMESTAMP DEFAULT CURRENT_TIMESTAMP", insertable=false, updatable=false)
	@Temporal(TemporalType.TIMESTAMP)
	private Date created;

	@OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
	@JoinColumn(name = "clinic_id")
	private List<Review> reviews;

	@JsonInclude(JsonInclude.Include.NON_NULL)
	@JoinTable(name = "doctors_clinics", joinColumns = @JoinColumn(name = "clinic_id") , inverseJoinColumns = @JoinColumn(name = "doctor_id") )
	@ManyToMany(fetch = FetchType.LAZY)
	private List<Doctor> doctors;

	@JoinTable(name = "clinics_regions", joinColumns = @JoinColumn(name = "clinic_id") , inverseJoinColumns = @JoinColumn(name = "region_id") )
	@ManyToOne(fetch = FetchType.EAGER)
	private Region regions;

	@JoinTable(name = "clinics_specialities", joinColumns = @JoinColumn(name = "clinic_id") , inverseJoinColumns = @JoinColumn(name = "specialities_id") )
	@ManyToMany(fetch = FetchType.LAZY)
	private List<Speciality> specialities;
	
//	@OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval=true)
//	@JoinColumn(name = "clinic_id")
//	private List<Schedule> schedules;
	
	@JoinTable(name = "clinics_insuranceCompanies", joinColumns = @JoinColumn(name = "clinic_id") , inverseJoinColumns = @JoinColumn(name = "company_id") )
	@ManyToMany(fetch = FetchType.LAZY)
	private List<InsuranceCompany> insuranceCompanies;
	
	
	@JsonInclude(JsonInclude.Include.NON_NULL)
	@JoinTable(name = "clinics_clinicprofiles", joinColumns = @JoinColumn(name = "clinic_id") , inverseJoinColumns = @JoinColumn(name = "clinicprofile_id") )
	@OneToOne(optional = false, fetch = FetchType.LAZY)
	private ClinicProfile clinicProfile;

	public Long getClinic_id() {
		return clinic_id;
	}

	public void setClinic_id(Long clinic_id) {
		this.clinic_id = clinic_id;
	}

	public String getCommercial_name() {
		return commercial_name;
	}

	public void setCommercial_name(String commercial_name) {
		this.commercial_name = commercial_name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getGps_coord() {
		return gps_coord;
	}

	public void setGps_coord(String gps_coord) {
		this.gps_coord = gps_coord;
	}

	public String getSchedule() {
		return schedule;
	}

	public void setSchedule(String schedule) {
		this.schedule = schedule;
	}

	public List<Doctor> getDoctors() {
		return doctors;
	}

	public void setDoctors(List<Doctor> doctors) {
		this.doctors = doctors;
	}

	public Region getRegions() {
		return regions;
	}

	public void setRegions(Region regions) {
		this.regions = regions;
	}

	public List<Speciality> getSpecialities() {
		return specialities;
	}

	public void setSpecialities(List<Speciality> specialities) {
		this.specialities = specialities;
	}

	public String getImage() {
		return image;
	}

	public void setImage(String image) {
		this.image = image;
	}

	public String getMap() {
		return map;
	}

	public void setMap(String map) {
		this.map = map;
	}

	public String getDistanceWalk() {
		return distanceWalk;
	}

	public void setDistanceWalk(String distanceWalk) {
		this.distanceWalk = distanceWalk;
	}

	public String getDistanceCar() {
		return distanceCar;
	}

	public void setDistanceCar(String distanceCar) {
		this.distanceCar = distanceCar;
	}

	public boolean isNetwork() {
		return network;
	}

	public void setNetwork(boolean network) {
		this.network = network;
	}

	public ClinicProfile getClinicProfile() {
		return clinicProfile;
	}

	public void setClinicProfile(ClinicProfile clinicProfile) {
		this.clinicProfile = clinicProfile;
	}

	public Date getCreated() {
		return created;
	}

	public void setCreated(Date created) {
		this.created = created;
	}

	public int getRating() {
		return rating;
	}

	public void setRating(int rating) {
		this.rating = rating;
	}

	public int getReviewsNumber() {
		return reviewsNumber;
	}

	public void setReviewsNumber(int reviewsNumber) {
		this.reviewsNumber = reviewsNumber;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public List<Review> getReviews() {
		return reviews;
	}

	public void setReviews(List<Review> reviews) {
		this.reviews = reviews;
	}

}
