package com.demshin.medpro.entities;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "price")
public class Price implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	// @EmbeddedId
	// PriceOwner owner;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "price_id")
	private int price_id;

	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name = "clinic_id", insertable = false, updatable = false)
	private Clinic clinic;
	
	@ManyToOne(fetch=FetchType.EAGER)
	@JoinColumn(name = "doctor_id", insertable = false, updatable = false)
	private Doctor doctor;

	@Column(name = "price")
	private BigDecimal price;

	public Price() {
		super();
		// TODO Auto-generated constructor stub
	}

	// public PriceOwner getOwner() {
	// return owner;
	// }
	//
	// public void setOwner(PriceOwner owner) {
	// this.owner = owner;
	// }

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public int getPrice_id() {
		return price_id;
	}

	public void setPrice_id(int price_id) {
		this.price_id = price_id;
	}

	public Clinic getClinic() {
		return clinic;
	}

	public void setClinic(Clinic clinic) {
		this.clinic = clinic;
	}

	public Doctor getDoctor() {
		return doctor;
	}

	public void setDoctor(Doctor doctor) {
		this.doctor = doctor;
	}
}
