package com.demshin.medpro.dto;

public class DoctorShort {
	private Long doctor_id;
	private String firstName;
	private String image;
	private String lastName;

	public Long getDoctor_id() {
		return doctor_id;
	}

	public void setDoctor_id(Long doctor_id) {
		this.doctor_id = doctor_id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getImage() {
		return image;
	}

	public void setImage(String image) {
		this.image = image;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public DoctorShort(Long doctor_id, String firstName, String lastName, String image) {
		super();
		this.doctor_id = doctor_id;
		this.firstName = firstName;
		this.image = image;
		this.lastName = lastName;
	}

}
