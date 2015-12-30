package com.demshin.medpro.entities;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Table;

@Entity
@Table(name = "clinicwithprice")
public class ClinicPrice implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@EmbeddedId
	ClinicDoctorId id;

	@Column(name = "commercial_name")
	private String commercial_name;

	@Column(name = "address")
	private String address;

	@Column(name = "image")
	private String image;

	@Column(name = "price")
	private BigDecimal price;

	public ClinicPrice() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ClinicDoctorId getId() {
		return id;
	}

	public void setId(ClinicDoctorId id) {
		this.id = id;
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

	public String getImage() {
		return image;
	}

	public void setImage(String image) {
		this.image = image;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

}
