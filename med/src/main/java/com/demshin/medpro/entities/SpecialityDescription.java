package com.demshin.medpro.entities;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

@Entity
@Table(name = "specialitydescription")
public class SpecialityDescription {
	@Column(name = "description_id")
	private String descriptionId;
	@Column(name = "description_text")
	private String descriptionText;

	public SpecialityDescription() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getDescriptionId() {
		return descriptionId;
	}

	public void setDescriptionId(String descriptionId) {
		this.descriptionId = descriptionId;
	}

	public String getDescriptionText() {
		return descriptionText;
	}

	public void setDescriptionText(String descriptionText) {
		this.descriptionText = descriptionText;
	}
}
