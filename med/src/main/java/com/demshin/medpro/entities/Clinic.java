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
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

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

	@Column(name = "reviews")
	private int reviews;

	@Column(name = "map")
	private String map;

	@Transient
	private String distanceWalk;

	@Transient
	private String distanceCar;

	public int getRating() {
		return rating;
	}
	
	@Column(name = "children")
	private boolean children;
	
	@Column(name = "home")
	private boolean home;

	@Column(name = "description")
	private String description;

	@Column(name = "schedule")
	private String schedule;

	public void setRating(int rating) {
		this.rating = rating;
	}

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
	@ManyToOne(fetch = FetchType.EAGER)
	private Region region;

	@JoinTable(name = "clinics_specialities", joinColumns = @JoinColumn(name = "clinic_id") , inverseJoinColumns = @JoinColumn(name = "specialities_id") )
	@ManyToMany(fetch = FetchType.LAZY)
	private List<Speciality> specialities;
	
	@JoinTable(name = "clinics_clinicprofiles", joinColumns = @JoinColumn(name = "clinic_id") , inverseJoinColumns = @JoinColumn(name = "clinicprofile_id") )
	@OneToOne(fetch = FetchType.LAZY)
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

	// public List<District> getDistricts() {
	// return districts;
	// }
	//
	// public void setDistricts(List<District> districts) {
	// this.districts = districts;
	// }

	public Region getRegion() {
		return region;
	}

	public void setRegion(Region region) {
		this.region = region;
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

	public int getReviews() {
		return reviews;
	}

	public void setReviews(int reviews) {
		this.reviews = reviews;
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

	public ClinicProfile getClinicProfile() {
		return clinicProfile;
	}

	public void setClinicProfile(ClinicProfile clinicProfile) {
		this.clinicProfile = clinicProfile;
	}

	// public List<Rating> getRatings() {
	// return ratings;
	// }
	//
	// public void setRatings(List<Rating> ratings) {
	// this.ratings = ratings;
	// }

}
