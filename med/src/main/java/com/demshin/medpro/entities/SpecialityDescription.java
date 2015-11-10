package com.demshin.medpro.entities;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name = "specialitydescription")
public class SpecialityDescription {
	@Id
	@Column(name = "description_id")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long descriptionId;
	@Column(name = "description_text")
	private String descriptionText;

	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="speciality_id")
	private Speciality speciality;

	public SpecialityDescription() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getDescriptionId() {
		return descriptionId;
	}

	public void setDescriptionId(Long descriptionId) {
		this.descriptionId = descriptionId;
	}

	public String getDescriptionText() {
		return descriptionText;
	}

	public void setDescriptionText(String descriptionText) {
		this.descriptionText = descriptionText;
	}
}
