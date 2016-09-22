package com.demshin.medpro.entities;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "doctorshort")
public class DoctorSimilar implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	@Column(name = "doctor_id")
	private Long doctor_id;
	@Id
	@Column(name = "speciality_id")
	private Long speciality_id;

	@Column(name = "firstname")
	private String firstName;

	@Column(name = "lastname")
	private String lastName;

	@Column(name = "image")
	private String image;

	@Column(name = "rating")
	private Integer rating;

	@Column(name = "reviewsnumber")
	private Integer reviewsNumber;

	@Column(name = "kids")
	private boolean kids;

	@Column(name = "home")
	private boolean home;

	public DoctorSimilar() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getDoctor_id() {
		return doctor_id;
	}

	public void setDoctor_id(Long doctor_id) {
		this.doctor_id = doctor_id;
	}

	public Long getSpeciality_id() {
		return speciality_id;
	}

	public void setSpeciality_id(Long speciality_id) {
		this.speciality_id = speciality_id;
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

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((doctor_id == null) ? 0 : doctor_id.hashCode());
		result = prime * result + ((firstName == null) ? 0 : firstName.hashCode());
		result = prime * result + (home ? 1231 : 1237);
		result = prime * result + ((image == null) ? 0 : image.hashCode());
		result = prime * result + (kids ? 1231 : 1237);
		result = prime * result + ((lastName == null) ? 0 : lastName.hashCode());
		result = prime * result + ((rating == null) ? 0 : rating.hashCode());
		result = prime * result + ((reviewsNumber == null) ? 0 : reviewsNumber.hashCode());
		result = prime * result + ((speciality_id == null) ? 0 : speciality_id.hashCode());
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
		DoctorSimilar other = (DoctorSimilar) obj;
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
		if (home != other.home)
			return false;
		if (image == null) {
			if (other.image != null)
				return false;
		} else if (!image.equals(other.image))
			return false;
		if (kids != other.kids)
			return false;
		if (lastName == null) {
			if (other.lastName != null)
				return false;
		} else if (!lastName.equals(other.lastName))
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
		if (speciality_id == null) {
			if (other.speciality_id != null)
				return false;
		} else if (!speciality_id.equals(other.speciality_id))
			return false;
		return true;
	}
}
