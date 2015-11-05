package com.demshin.medpro.entities;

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

	@Column(name = "official_name")
	private String official_name;

	@Column(name = "nif")
	private String nif;

	@Column(name = "cae")
	private String cae;

	@Column(name = "address")
	private String address;

	@Column(name = "postcode")
	private String postcode;

	@Column(name = "gps_coord")
	private String gps_coord;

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

	@Column(name = "schedule")
	private String schedule;

	@Column(name = "image")
	private String image;

	@Column(name = "description")
	private String description;
	
	public String getRating() {
		return rating;
	}

	public void setRating(String rating) {
		this.rating = rating;
	}

	@Column(name = "rating")
	private String rating;

	// @OneToMany(fetch=FetchType.EAGER, cascade = CascadeType.ALL)
	// @JoinTable( name="clinics_ratings",
	// joinColumns=@JoinColumn(name="clinic_id"),
	// inverseJoinColumns=@JoinColumn(name="rating_id"))
	// private List<Rating> ratings;

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@JoinTable(name = "doctors_clinics", joinColumns = @JoinColumn(name = "clinic_id") , inverseJoinColumns = @JoinColumn(name = "doctor_id") )
	@ManyToMany(fetch = FetchType.LAZY)
	private List<Doctor> doctors;

	// @JoinTable(name = "clinics_districts", joinColumns = @JoinColumn(name =
	// "clinic_id") , inverseJoinColumns = @JoinColumn(name = "district_id") )
	// @ManyToMany(fetch = FetchType.EAGER)
	// private List<District> districts;

	@JoinTable(name = "clinics_regions", joinColumns = @JoinColumn(name = "clinic_id") , inverseJoinColumns = @JoinColumn(name = "region_id") )
	@ManyToMany(fetch = FetchType.LAZY)
	private List<Region> regions;

	@JoinTable(name = "clinics_specialities", joinColumns = @JoinColumn(name = "clinic_id") , inverseJoinColumns = @JoinColumn(name = "specialities_id") )
	@ManyToMany(fetch = FetchType.LAZY)
	private List<Speciality> specialities;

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

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPostcode() {
		return postcode;
	}

	public void setPostcode(String postcode) {
		this.postcode = postcode;
	}

	public String getGps_coord() {
		return gps_coord;
	}

	public void setGps_coord(String gps_coord) {
		this.gps_coord = gps_coord;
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

	// public List<District> getDistricts() {
	// return districts;
	// }
	//
	// public void setDistricts(List<District> districts) {
	// this.districts = districts;
	// }

	public List<Region> getRegions() {
		return regions;
	}

	public void setRegions(List<Region> regions) {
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

	// public List<Rating> getRatings() {
	// return ratings;
	// }
	//
	// public void setRatings(List<Rating> ratings) {
	// this.ratings = ratings;
	// }

}
