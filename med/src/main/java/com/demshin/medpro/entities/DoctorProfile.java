package com.demshin.medpro.entities;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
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
import javax.persistence.Lob;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import com.demshin.medpro.dto.DoctorProfileDTO;

@Entity
@Table(name = "doctorprofile")
public class DoctorProfile {

	@Id
	@Column(name = "doctorprofile_id")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long doctorprofile_id;

	@Column(name = "startedworking")
	private int startedWorking;

	@Column(name = "image")
	private String image;

	@Column(name = "rating", columnDefinition = "INT(2) default '0'")
	private Integer rating;

	@Column(name = "services")
	private String services;

	@Column(name = "courses")
	private String courses;

	@Column(name = "reviewsnumber", columnDefinition = "INT(12) default '0'")
	private Integer reviewsNumber;

	@Lob
	@Column(name = "description")
	private String description;

	@Column(name = "education")
	private String education;

	@Column(name = "kids", columnDefinition = "Boolean default false")
	private boolean kids;

	@Column(name = "home", columnDefinition = "Boolean default false")
	private boolean home;

	@Column(name = "price")
	private BigDecimal price;

	@Column(name = "specialitiesInString")
	private String specialitiesInString;

	@OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
	@JoinColumn(name = "doctorprofile_id")
	private Set<Review> reviews = new HashSet<Review>();

	@OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@JoinColumn(name = "clinic_id")
	private Clinic clinic;

	@Column(name = "created", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP", insertable = false, updatable = false)
	@Temporal(TemporalType.TIMESTAMP)
	private Date created;

	@OneToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval=true)
	@JoinColumn(name = "doctorprofile_id")
	@OrderBy("startingdate ASC")
	private List<Vacation> vacations = new ArrayList<>();

	@ManyToOne
	private DoctorBase doctorBase;

	@JoinTable(name = "doctorprofile_speciality", joinColumns = @JoinColumn(name = "doctorprofile_id") , inverseJoinColumns = @JoinColumn(name = "speciality_id") )
	@ManyToMany(fetch = FetchType.EAGER)
	private Set<Speciality> specialities = new HashSet<Speciality>();

	// @ManyToOne(fetch = FetchType.LAZY)
	// @JoinTable(name = "doctor_state", joinColumns = { @JoinColumn(name =
	// "doctor_id") }, inverseJoinColumns = {
	// @JoinColumn(name = "state_id") })
	// private State state = new State();

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "state_id")
	private State state = new State();

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "region_id")
	private Region region;

	public Long getDoctorprofile_id() {
		return doctorprofile_id;
	}

	public void setDoctorprofile_id(Long doctorprofile_id) {
		this.doctorprofile_id = doctorprofile_id;
	}

	public int getStartedWorking() {
		return startedWorking;
	}

	public void setStartedWorking(int startedWorking) {
		this.startedWorking = startedWorking;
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

	public Integer getReviewsNumber() {
		return reviewsNumber;
	}

	public void setReviewsNumber(Integer reviewsNumber) {
		this.reviewsNumber = reviewsNumber;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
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

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public Set<Review> getReviews() {
		return reviews;
	}

	public void setReviews(Set<Review> reviews) {
		this.reviews = reviews;
	}

	public Clinic getClinic() {
		return clinic;
	}

	public void setClinic(Clinic clinic) {
		this.clinic = clinic;
	}

	public Date getCreated() {
		return created;
	}

	public void setCreated(Date created) {
		this.created = created;
	}

	public Set<Speciality> getSpecialities() {
		return specialities;
	}

	public void setSpecialities(Set<Speciality> specialities) {
		this.specialities = specialities;
	}

	public State getState() {
		return state;
	}

	public void setState(State state) {
		this.state = state;
	}

	public DoctorProfile() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getSpecialitiesInString() {
		return specialitiesInString;
	}

	public void setSpecialitiesInString(String specialitiesInString) {
		this.specialitiesInString = specialitiesInString;
	}

	public Region getRegion() {
		return region;
	}

	public void setRegion(Region region) {
		this.region = region;
	}

	public DoctorBase getDoctorBase() {
		return doctorBase;
	}

	public void setDoctorBase(DoctorBase doctorBase) {
		this.doctorBase = doctorBase;
	}

	public String getEducation() {
		return education;
	}

	public void setEducation(String education) {
		this.education = education;
	}

	public DoctorProfile(DoctorProfileDTO doctorProfileDTO) {
		this.clinic = doctorProfileDTO.getClinic();
		this.doctorBase = doctorProfileDTO.getDoctorBase();
		this.courses = doctorProfileDTO.getCourses();
		this.created = doctorProfileDTO.getCreated();
		this.description = doctorProfileDTO.getDescription();
		this.doctorprofile_id = doctorProfileDTO.getDoctorprofile_id();
		this.education = doctorProfileDTO.getEducation();
		this.home = doctorProfileDTO.isHome();
		this.image = doctorProfileDTO.getImage();
		this.kids = doctorProfileDTO.isKids();
		this.price = doctorProfileDTO.getPrice();
		this.rating = doctorProfileDTO.getRating();
		this.reviewsNumber = doctorProfileDTO.getReviewsNumber();
		this.services = doctorProfileDTO.getServices();
		this.startedWorking = doctorProfileDTO.getStartedWorking();
		this.specialities = doctorProfileDTO.getSpecialities();
		this.specialitiesInString = doctorProfileDTO.getSpecialitiesInString();
		this.region = clinic.getRegions();
		this.reviews = doctorProfileDTO.getReviews();
		this.state = doctorProfileDTO.getState();
		this.vacations=doctorProfileDTO.getVacations();
	}

	public List<Vacation> getVacations() {
		return vacations;
	}

	public void setVacations(List<Vacation> vacations) {
		this.vacations = vacations;
	}

}
