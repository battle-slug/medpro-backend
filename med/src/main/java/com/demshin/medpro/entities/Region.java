package com.demshin.medpro.entities;

import java.io.Serializable;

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
@Table(name = "region")
public class Region implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name = "region_id")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long region_id;

	@Column(name = "regname", length = 50, nullable = false)
	private String regName;
//
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "district_id")
	private District district;

	// @JoinTable(
	// name = "doctors_regions",joinColumns = @JoinColumn(name = "region_id"),
	// inverseJoinColumns = @JoinColumn(name = "doctor_id")
	// )
	//
	// @ManyToMany
	// private List<Doctor> doctors;

	public Region() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Region(String regName) {
		this.regName = regName;
	}

	public String getRegName() {
		return regName;
	}

	public void setRegName(String regName) {
		this.regName = regName;
	}

	public Long getRegion_id() {
		return region_id;
	}

	public void setRegion_id(Long region_id) {
		this.region_id = region_id;
	}

//	public District getDistrict() {
//		return district;
//	}
//
//	public void setDistrict(District district) {
//		this.district = district;
//	}

	// public List<Doctor> getDoctors() {
	// return doctors;
	// }
	//
	// public void setDoctors(List<Doctor> doctors) {
	// this.doctors = doctors;
	// }

}
