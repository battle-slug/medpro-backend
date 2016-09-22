package com.demshin.medpro.entities;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "doctorwithprice")
public class DoctorPrice implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	@Column(name = "doctor_id")
	private Long doctor_id;
	@Id
	@Column(name = "clinic_id")
	private Long clinic_id;

	@Column(name = "firstname")
	private String firstName;

	@Column(name = "lastname")
	private String lastName;

	@Column(name = "startedworking")
	private int startedWorking;

	@Column(name = "image")
	private String image;

	@Column(name = "rating")
	private Integer rating;

	@Column(name = "services")
	private String services;

	@Column(name = "reviewsnumber")
	private Integer reviewsNumber;

	@Column(name = "description")
	private String description;

	@Column(name = "price")
	private BigDecimal price;

//	@JoinTable(name = "doctor_speciality", joinColumns = { @JoinColumn(table = "doctor_speciality", name = "doctor_id"),
//			@JoinColumn(table = "clinic_speciality", name = "clinic_id") })
//	@ManyToMany(fetch = FetchType.LAZY)
//	private Set<Speciality> specialities;

	public DoctorPrice() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getDoctor_id() {
		return doctor_id;
	}

	public void setDoctor_id(Long doctor_id) {
		this.doctor_id = doctor_id;
	}

	public Long getClinic_id() {
		return clinic_id;
	}

	public void setClinic_id(Long clinic_id) {
		this.clinic_id = clinic_id;
	}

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

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

//	public Set<Speciality> getSpecialities() {
//		return specialities;
//	}
//
//	public void setSpecialities(Set<Speciality> specialities) {
//		this.specialities = specialities;
//	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((clinic_id == null) ? 0 : clinic_id.hashCode());
		result = prime * result + ((description == null) ? 0 : description.hashCode());
		result = prime * result + ((doctor_id == null) ? 0 : doctor_id.hashCode());
		result = prime * result + ((firstName == null) ? 0 : firstName.hashCode());
		result = prime * result + ((image == null) ? 0 : image.hashCode());
		result = prime * result + ((lastName == null) ? 0 : lastName.hashCode());
		result = prime * result + ((price == null) ? 0 : price.hashCode());
		result = prime * result + ((rating == null) ? 0 : rating.hashCode());
		result = prime * result + ((reviewsNumber == null) ? 0 : reviewsNumber.hashCode());
		result = prime * result + ((services == null) ? 0 : services.hashCode());
		result = prime * result + startedWorking;
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		DoctorPrice other = (DoctorPrice) obj;
		if (clinic_id == null) {
			if (other.clinic_id != null)
				return false;
		} else if (!clinic_id.equals(other.clinic_id))
			return false;
		if (description == null) {
			if (other.description != null)
				return false;
		} else if (!description.equals(other.description))
			return false;
		if (doctor_id == null) {
			if (other.doctor_id != null)
				return false;
		} else if (!doctor_id.equals(other.doctor_id))
			return false;
		if (firstName == null) {
			if (other.firstName != null)
				return false;
		} else if (!firstName.equals(other.firstName))
			return false;
		if (image == null) {
			if (other.image != null)
				return false;
		} else if (!image.equals(other.image))
			return false;
		if (lastName == null) {
			if (other.lastName != null)
				return false;
		} else if (!lastName.equals(other.lastName))
			return false;
		if (price == null) {
			if (other.price != null)
				return false;
		} else if (!price.equals(other.price))
			return false;
		if (rating == null) {
			if (other.rating != null)
				return false;
		} else if (!rating.equals(other.rating))
			return false;
		if (reviewsNumber == null) {
			if (other.reviewsNumber != null)
				return false;
		} else if (!reviewsNumber.equals(other.reviewsNumber))
			return false;
		if (services == null) {
			if (other.services != null)
				return false;
		} else if (!services.equals(other.services))
			return false;
		if (startedWorking != other.startedWorking)
			return false;
		return true;
	}

}
