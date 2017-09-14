package com.demshin.medpro.dto;

import java.util.List;
import java.util.Set;

import com.demshin.medpro.entities.Doctor;
import com.demshin.medpro.entities.InsuranceCompany;
import com.demshin.medpro.entities.Promo;
import com.demshin.medpro.entities.Region;
import com.demshin.medpro.entities.Review;
import com.demshin.medpro.entities.Speciality;

public class ClinicShortDTO {

	private Long clinic_id;

	private String commercial_name;

	private String address;

	private String image;

	private Integer rating;

	private Integer reviewsNumber;

	private Boolean network;

	private String description;

	private String schedule;

	private String phone;

	private String email;

	private String web;

	private List<Review> reviews;

	private Set<Promo> promos;

	private List<Doctor> doctors;

	private Region regions;

	private Set<Speciality> specialities;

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

	public Integer getReviewsNumber() {
		return reviewsNumber;
	}

	public void setReviewsNumber(Integer reviewsNumber) {
		this.reviewsNumber = reviewsNumber;
	}

	public Boolean isNetwork() {
		return network;
	}

	public void setNetwork(boolean network) {
		this.network = network;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getSchedule() {
		return schedule;
	}

	public void setSchedule(String schedule) {
		this.schedule = schedule;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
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

	public List<Review> getReviews() {
		return reviews;
	}

	public void setReviews(List<Review> reviews) {
		this.reviews = reviews;
	}

	public Set<Promo> getPromos() {
		return promos;
	}

	public void setPromos(Set<Promo> promos) {
		this.promos = promos;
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

	public Set<Speciality> getSpecialities() {
		return specialities;
	}

	public void setSpecialities(Set<Speciality> specialities) {
		this.specialities = specialities;
	}

	public Set<InsuranceCompany> getInsuranceCompanies() {
		return insuranceCompanies;
	}

	public void setInsuranceCompanies(Set<InsuranceCompany> insuranceCompanies) {
		this.insuranceCompanies = insuranceCompanies;
	}
}
