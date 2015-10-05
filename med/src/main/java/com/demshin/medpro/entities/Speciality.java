package com.demshin.medpro.entities;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "specialities")
public class Speciality {

	@Id
	@Column(name = "speciality_id")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long speciality_id;

	@Column(name = "specname", length = 50, nullable = false)
	private String specName;

	public Speciality() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Speciality(String specName) {
		this.specName=specName;
	}

	public String getSpecName() {
		return specName;
	}

	public void setSpecName(String specName) {
		this.specName = specName;
	}

	public Long getSpeciality_id() {
		return speciality_id;
	}

	public void setSpeciality_id(Long speciality_id) {
		this.speciality_id = speciality_id;
	}

}
