package com.demshin.medpro.entities;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToMany;
import javax.persistence.Table;

@Entity
@Table(name = "insurance_company")
public class InsuranceCompany {
	@Id
	@Column(name = "company_id")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long company_id;

	@Column(name = "name")
	private String name;

	@Column(name = "registration_id")
	private String registrationId;

//	@ManyToMany(fetch = FetchType.LAZY)
//	@JoinColumn(name="clinic_id")
//	private List<Clinic> clinics;
	
	public InsuranceCompany() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getCompany_id() {
		return company_id;
	}

	public void setCompany_id(Long company_id) {
		this.company_id = company_id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getRegistrationId() {
		return registrationId;
	}

	public void setRegistrationId(String registrationId) {
		this.registrationId = registrationId;
	}
}
