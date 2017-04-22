package com.demshin.medpro.entities;

import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "counter")
public class Counters {
	
	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;

	@Column(name = "quantityOfClinics")
	private int quantityOfClinics;

	@Column(name = "quantityOfDoctors")
	private int quantityOfDoctors; 

	@Column(name = "quantityOfAppointments")
	private int quantityOfAppointments;

	@Column(name = "quantityOfReviews")
	private int quantityOfReviews;
	
	@Column(name = "timestamp")
	private Timestamp timestamp;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Timestamp getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	public Counters() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getQuantityOfClinics() {
		return quantityOfClinics;
	}

	public void setQuantityOfClinics(int quantityOfClinics) {
		this.quantityOfClinics = quantityOfClinics;
	}

	public int getQuantityOfDoctors() {
		return quantityOfDoctors;
	}

	public void setQuantityOfDoctors(int quantityOfDoctors) {
		this.quantityOfDoctors = quantityOfDoctors;
	}

	public int getQuantityOfAppointments() {
		return quantityOfAppointments;
	}

	public void setQuantityOfAppointments(int quantityOfAppointments) {
		this.quantityOfAppointments = quantityOfAppointments;
	}

	public int getQuantityOfReviews() {
		return quantityOfReviews;
	}

	public void setQuantityOfReviews(int quantityOfReviews) {
		this.quantityOfReviews = quantityOfReviews;
	}

	public void incrementReviewsNumber() {
		this.quantityOfReviews++;
	}
	public void incrementAppointmentsNumber() {
		this.quantityOfAppointments++;
	}
	public void incrementDoctorsNumber() {
		this.quantityOfDoctors++;
	}
	public void incrementClinicNumber() {
		this.quantityOfClinics++;
	}
}
