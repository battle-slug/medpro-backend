package com.demshin.medpro.entities;

import java.io.Serializable;
import java.util.Date;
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
import javax.persistence.Lob;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

@Entity
@Table(name = "clinic")
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "clinic_id")
public class Clinic implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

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

	@Column(name = "rating", columnDefinition = "INT(2) default '0'")
	private Integer rating;

	@Column(name = "reviewsnumber", columnDefinition = "INT(12) default '0'")
	private Integer reviewsNumber;

	@Column(name = "map")
	private String map;

	@Transient
	private String distanceWalk;

	@Transient
	@JsonDeserialize
	private String imageBase64;

	@Transient
	private String distanceCar;

	@Column(name = "network")
	private boolean network;

	@Lob
	@Column(name = "description")
	private String description;

	@Column(name = "schedule")
	private String schedule;

	@Column(name = "official_name")
	private String official_name;

	@Column(name = "nif")
	private String nif;

	@Column(name = "cae")
	private String cae;

	@Column(name = "postcode")
	private String postcode;

	@Column(name = "phone")
	private String phone;

	@Column(name = "fax")
	private String fax;

	@Column(name = "telemovel")
	private String telemovel;

	@Column(name = "email")
	private String email;

	@Column(name = "web")
	private String web;

	@Column(name = "created", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP", insertable = false, updatable = false)
	@Temporal(TemporalType.TIMESTAMP)
	private Date created;
	@JsonIgnore
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "createdby", updatable = false)
	private User createdBy;

	@Column(name = "changed", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
	@Temporal(TemporalType.TIMESTAMP)
	private Date changed;
	@JsonIgnore
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "changedby")
	private User changedBy;

	@OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
	@JoinColumn(name = "clinic_id")
	private Set<Review> reviews;

	@OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
	private Set<Promo> promos;

	@JoinTable(name = "doctor_clinic", joinColumns = @JoinColumn(name = "clinic_id") , inverseJoinColumns = @JoinColumn(name = "doctor_id") )
	@ManyToMany(fetch = FetchType.LAZY)
	private Set<Doctor> doctors;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "accounttype_id")
	private AccountType accountType;

	@Column(name = "paidTill", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
	@Temporal(TemporalType.TIMESTAMP)
	private Date paidTill;

	@JoinTable(name = "clinic_region", joinColumns = @JoinColumn(name = "clinic_id") , inverseJoinColumns = @JoinColumn(name = "region_id") )
	@ManyToOne(fetch = FetchType.EAGER)
	private Region regions;

	@JoinTable(name = "clinic_speciality", joinColumns = @JoinColumn(name = "clinic_id") , inverseJoinColumns = @JoinColumn(name = "speciality_id") )
	@ManyToMany(fetch = FetchType.LAZY)
	private Set<Speciality> specialities;

	@ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.PERSIST)
	@JoinTable(name = "clinic_state", joinColumns = { @JoinColumn(name = "clinic_id") }, inverseJoinColumns = {
			@JoinColumn(name = "state_id") })
	private State state = new State();

	@JoinTable(name = "insurance_company_clinic", joinColumns = @JoinColumn(name = "clinic_id") , inverseJoinColumns = @JoinColumn(name = "insurancecompany_id") )
	@ManyToMany(fetch = FetchType.LAZY)
	private Set<InsuranceCompany> insuranceCompanies;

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

	public Region getRegions() {
		return regions;
	}

	public void setRegions(Region regions) {
		this.regions = regions;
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

	public Date getCreated() {
		return created;
	}

	public void setCreated(Date created) {
		this.created = created;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Set<Review> getReviews() {
		return reviews;
	}

	public void setReviews(Set<Review> reviews) {
		this.reviews = reviews;
	}

	public Set<Doctor> getDoctors() {
		return doctors;
	}

	public void setDoctors(Set<Doctor> doctors) {
		this.doctors = doctors;
	}

	public Set<Speciality> getSpecialities() {
		return specialities;
	}

	public void setSpecialities(Set<Speciality> specialities) {
		this.specialities = specialities;
	}

	public String getOfficial_name() {
		return official_name;
	}

	public void setOfficial_name(String official_name) {
		this.official_name = official_name;
	}

	public String getNif() {
		return nif;
	}

	public void setNif(String nif) {
		this.nif = nif;
	}

	public String getCae() {
		return cae;
	}

	public void setCae(String cae) {
		this.cae = cae;
	}

	public String getPostcode() {
		return postcode;
	}

	public void setPostcode(String postcode) {
		this.postcode = postcode;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getFax() {
		return fax;
	}

	public void setFax(String fax) {
		this.fax = fax;
	}

	public String getTelemovel() {
		return telemovel;
	}

	public void setTelemovel(String telemovel) {
		this.telemovel = telemovel;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getWeb() {
		return web;
	}

	public void setWeb(String web) {
		this.web = web;
	}

	public Clinic(Set<Review> reviews, Set<Doctor> doctors, Set<Speciality> specialities) {
		super();
		this.reviews = reviews;
		this.doctors = doctors;
		this.specialities = specialities;
	}

	public Clinic() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Set<Promo> getPromos() {
		return promos;
	}

	public void setPromos(Set<Promo> promos) {
		this.promos = promos;
	}

	public State getState() {
		return state;
	}

	public void setState(State state) {
		this.state = state;
	}

	public Set<InsuranceCompany> getInsuranceCompanies() {
		return insuranceCompanies;
	}

	public void setInsuranceCompanies(Set<InsuranceCompany> insuranceCompanies) {
		this.insuranceCompanies = insuranceCompanies;
	}

	public User getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(User createdBy) {
		this.createdBy = createdBy;
	}

	public Date getChanged() {
		return changed;
	}

	public void setChanged(Date changed) {
		this.changed = changed;
	}

	public User getChangedBy() {
		return changedBy;
	}

	public void setChangedBy(User changedBy) {
		this.changedBy = changedBy;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public AccountType getAccountType() {
		return accountType;
	}

	public void setAccountType(AccountType accountType) {
		this.accountType = accountType;
	}

	public Date getPaidTill() {
		return paidTill;
	}

	public void setPaidTill(Date paidTill) {
		this.paidTill = paidTill;
	}

	public String getImageBase64() {
		return imageBase64;
	}

	public void setImageBase64(String imageBase64) {
		this.imageBase64 = imageBase64;
	}

	public Integer getRating() {
		return rating;
	}

	public void setRating(Integer rating) {
		this.rating = rating;
	}

	public Integer getReviewsNumber() {
		return reviewsNumber;
	}

	public void setReviewsNumber(Integer reviewsNumber) {
		this.reviewsNumber = reviewsNumber;
	}
}
