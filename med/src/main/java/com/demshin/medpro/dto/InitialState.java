package com.demshin.medpro.dto;

import java.util.AbstractMap.SimpleEntry;
import java.util.ArrayList;
import java.util.List;

import com.demshin.medpro.entities.Clinic;
import com.demshin.medpro.entities.Doctor;

public class InitialState {
	private List<SimpleEntry<String, String>> optionsReg;
	private List<SimpleEntry<String, String>> optionsSpec;
	private Results doctors = new Results();
	private Results clinics = new Results();
	private Results discounts = new Results();
	private Doctor doctor = new Doctor();
	private Clinic clinic = new Clinic();
	private String searchType;
	private String home;
	private String kids;
	private String network;
	private String orderBy;
	private String regionId;
	private String specialityId;
	private String specName;
	private String distName;
	private List<?> similars = new ArrayList<>();
	private List<Doctor> clindocs = new ArrayList<>();

	public List<SimpleEntry<String, String>> getOptionsReg() {
		return optionsReg;
	}

	public void setOptionsReg(List<SimpleEntry<String, String>> optionsReg) {
		this.optionsReg = optionsReg;
	}

	public List<SimpleEntry<String, String>> getOptionsSpec() {
		return optionsSpec;
	}

	public void setOptionsSpec(List<SimpleEntry<String, String>> optionsSpec) {
		this.optionsSpec = optionsSpec;
	}

	public Results getDoctors() {
		return doctors;
	}

	public void setDoctors(Results doctors) {
		this.doctors = doctors;
	}

	public Results getClinics() {
		return clinics;
	}

	public void setClinics(Results clinics) {
		this.clinics = clinics;
	}

	public String getSearchType() {
		return searchType;
	}

	public void setSearchType(String searchType) {
		this.searchType = searchType;
	}

	public String getHome() {
		return home;
	}

	public void setHome(String home) {
		this.home = home;
	}

	public String getKids() {
		return kids;
	}

	public void setKids(String kids) {
		this.kids = kids;
	}

	public String getNetwork() {
		return network;
	}

	public void setNetwork(String network) {
		this.network = network;
	}

	public String getOrderBy() {
		return orderBy;
	}

	public void setOrderBy(String orderBy) {
		this.orderBy = orderBy;
	}

	public String getRegionId() {
		return regionId;
	}

	public void setRegionId(String regionId) {
		this.regionId = regionId;
	}

	public String getSpecialityId() {
		return specialityId;
	}

	public void setSpecialityId(String specialityId) {
		this.specialityId = specialityId;
	}

	public String getSpecName() {
		return specName;
	}

	public void setSpecName(String specName) {
		this.specName = specName;
	}

	public Doctor getDoctor() {
		return doctor;
	}

	public void setDoctor(Doctor doctor) {
		this.doctor = doctor;
	}

	public Clinic getClinic() {
		return clinic;
	}

	public void setClinic(Clinic clinic) {
		this.clinic = clinic;
	}

	public List<?> getSimilars() {
		return similars;
	}

	public void setSimilars(List<?> similars) {
		this.similars = similars;
	}

	public String getDistName() {
		return distName;
	}

	public void setDistName(String distName) {
		this.distName = distName;
	}

	public List<Doctor> getClindocs() {
		return clindocs;
	}

	public void setClindocs(List<Doctor> clindocs) {
		this.clindocs = clindocs;
	}

	public Results getDiscounts() {
		return discounts;
	}

	public void setDiscounts(Results discounts) {
		this.discounts = discounts;
	}

}
