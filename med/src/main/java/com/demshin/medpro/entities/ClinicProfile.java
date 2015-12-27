//package com.demshin.medpro.entities;
//
//import javax.persistence.Column;
//import javax.persistence.Entity;
//import javax.persistence.FetchType;
//import javax.persistence.GeneratedValue;
//import javax.persistence.GenerationType;
//import javax.persistence.Id;
//import javax.persistence.JoinColumn;
//import javax.persistence.OneToOne;
//import javax.persistence.Table;
//
//@Entity
//@Table(name = "clinic_profile")
//public class ClinicProfile {
//
//	@Id
//	@Column(name = "clinicprofile_id")
//	@GeneratedValue(strategy = GenerationType.AUTO)
//	private Long clinicprofile_id;
//
//	@Column(name = "official_name")
//	private String official_name;
//
//	@Column(name = "nif")
//	private String nif;
//
//	@Column(name = "cae")
//	private String cae;
//
//	@Column(name = "postcode")
//	private String postcode;
//
//	@Column(name = "phone")
//	private String phone;
//
//	@Column(name = "fax")
//	private String fax;
//
//	@Column(name = "telemovel")
//	private String telemovel;
//
//	@Column(name = "email")
//	private String email;
//
//	@Column(name = "web")
//	private String web;
//	
//	@OneToOne(fetch = FetchType.LAZY)
//	@JoinColumn(name="clinic_id")
//	private Clinic clinic;
//
//	public ClinicProfile() {
//		super();
//		// TODO Auto-generated constructor stub
//	}
//
//	public String getOfficial_name() {
//		return official_name;
//	}
//
//	public void setOfficial_name(String official_name) {
//		this.official_name = official_name;
//	}
//
//	public String getNif() {
//		return nif;
//	}
//
//	public void setNif(String nif) {
//		this.nif = nif;
//	}
//
//	public String getCae() {
//		return cae;
//	}
//
//	public void setCae(String cae) {
//		this.cae = cae;
//	}
//
//	public String getPostcode() {
//		return postcode;
//	}
//
//	public void setPostcode(String postcode) {
//		this.postcode = postcode;
//	}
//
//	public String getPhone() {
//		return phone;
//	}
//
//	public void setPhone(String phone) {
//		this.phone = phone;
//	}
//
//	public String getFax() {
//		return fax;
//	}
//
//	public void setFax(String fax) {
//		this.fax = fax;
//	}
//
//	public String getTelemovel() {
//		return telemovel;
//	}
//
//	public void setTelemovel(String telemovel) {
//		this.telemovel = telemovel;
//	}
//
//	public String getEmail() {
//		return email;
//	}
//
//	public void setEmail(String email) {
//		this.email = email;
//	}
//
//	public String getWeb() {
//		return web;
//	}
//
//	public void setWeb(String web) {
//		this.web = web;
//	}
//
//	public Long getClinicprofile_id() {
//		return clinicprofile_id;
//	}
//
//	public void setClinicprofile_id(Long clinicprofile_id) {
//		this.clinicprofile_id = clinicprofile_id;
//	}
//
//}
