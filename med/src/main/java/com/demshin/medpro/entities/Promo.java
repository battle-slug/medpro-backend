package com.demshin.medpro.entities;

import java.util.Date;
import java.util.Set;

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
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

@Entity
@Table(name = "promo")
@JsonIdentityInfo(generator=ObjectIdGenerators.PropertyGenerator.class, property="promo_id")
public class Promo {
	@Id
	@Column(name = "promo_id")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long promo_id;
	
	@Column(name = "clinic_id", insertable=false, updatable=false)
	private Long clinic_id;

	@Column(name = "image")
	private String image;

	@Column(name = "name")
	private String name;

	@Column(name = "text")
	private String text;

	@Column(name = "validfrom")
	@Temporal(TemporalType.DATE)
	private Date validFrom;

	@Column(name = "validTo")
	@Temporal(TemporalType.DATE)
	private Date validTo;

	@Column(name = "shown", columnDefinition = "boolean default true")
	private boolean shown;

	@ManyToMany(fetch = FetchType.EAGER)
	@JoinTable(name = "promo_speciality", joinColumns = @JoinColumn(name = "promo_id") , inverseJoinColumns = @JoinColumn(name = "speciality_id") )
	private Set<Speciality> specialities;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "clinic_id")
	@JsonIgnore
	private Clinic clinic;

	public Promo() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getImage() {
		return image;
	}

	public void setImage(String image) {
		this.image = image;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public Clinic getClinic() {
		return clinic;
	}

	public void setClinic(Clinic clinic) {
		this.clinic = clinic;
	}

	public Date getValidFrom() {
		return validFrom;
	}

	public void setValidFrom(Date validFrom) {
		this.validFrom = validFrom;
	}

	public Date getValidTo() {
		return validTo;
	}

	public void setValidTo(Date validTo) {
		this.validTo = validTo;
	}

	public boolean isShown() {
		return shown;
	}

	public void setShown(boolean shown) {
		this.shown = shown;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Set<Speciality> getSpecialities() {
		return specialities;
	}

	public void setSpecialities(Set<Speciality> specialities) {
		this.specialities = specialities;
	}

	public Long getPromo_id() {
		return promo_id;
	}

	public void setPromo_id(Long promo_id) {
		this.promo_id = promo_id;
	}

	public Long getClinic_id() {
		return clinic_id;
	}

	public void setClinic_id(Long clinic_id) {
		this.clinic_id = clinic_id;
	}

}
