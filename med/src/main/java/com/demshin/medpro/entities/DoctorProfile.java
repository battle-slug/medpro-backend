//package com.demshin.medpro.entities;
//
//import java.math.BigDecimal;
//import java.util.Date;
//import java.util.HashSet;
//import java.util.Set;
//
//import javax.persistence.CascadeType;
//import javax.persistence.Column;
//import javax.persistence.EmbeddedId;
//import javax.persistence.Entity;
//import javax.persistence.FetchType;
//import javax.persistence.JoinColumn;
//import javax.persistence.JoinTable;
//import javax.persistence.ManyToMany;
//import javax.persistence.ManyToOne;
//import javax.persistence.OneToMany;
//import javax.persistence.OneToOne;
//import javax.persistence.Table;
//import javax.persistence.Temporal;
//import javax.persistence.TemporalType;
//
//@Entity
//@Table(name = "doctorprofile")
//public class DoctorProfile {
//
//	@EmbeddedId
//	ClinicDoctorId id;
//
//	@Column(name = "startedworking")
//	private int startedWorking;
//
//	@Column(name = "image")
//	private String image;
//
//	@Column(name = "rating")
//	private Integer rating;
//
//	@Column(name = "services")
//	private String services;
//
//	@Column(name = "courses")
//	private String courses;
//
//	@Column(name = "reviewsnumber")
//	private Integer reviewsNumber;
//
//	@Column(name = "description")
//	private String description;
//
//	@Column(name = "kids")
//	private boolean kids;
//
//	@Column(name = "home")
//	private boolean home;
//
//	@Column(name = "price")
//	private BigDecimal price;
//
//	@OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
//	@JoinColumn(name = "doctorprofile_id")
//	private Set<Review> reviews = new HashSet<Review>();
//	
//	@OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
//	@JoinColumn(name = "clinic_id")
//	private Clinic clinic;
//
//	@Column(name = "created", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP", insertable = false, updatable = false)
//	@Temporal(TemporalType.TIMESTAMP)
//
//	private Date created;
//
//	@JoinTable(name = "doctorprofile_speciality", joinColumns = @JoinColumn(name = "doctorprofile_id") , inverseJoinColumns = @JoinColumn(name = "speciality_id") )
//	@ManyToMany(fetch = FetchType.EAGER)
//	private Set<Speciality> specialities;
//
//	// @ManyToOne(fetch = FetchType.LAZY)
//	// @JoinTable(name = "doctor_state", joinColumns = { @JoinColumn(name =
//	// "doctor_id") }, inverseJoinColumns = {
//	// @JoinColumn(name = "state_id") })
//	// private State state = new State();
//
//	@ManyToOne(fetch = FetchType.LAZY)
//	@JoinColumn(name = "state_id")
//	private State state = new State();
//
//	@JoinTable(name = "doctorprofile_region", joinColumns = @JoinColumn(name = "doctorprofile_id") , inverseJoinColumns = @JoinColumn(name = "region_id") )
//	@ManyToMany(fetch = FetchType.LAZY)
//	private Set<Region> regions;
//	
//	
//	
//}
