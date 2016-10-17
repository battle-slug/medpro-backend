package com.demshin.medpro.entities;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "fakeoption")
public class Option {

	@Id
	@Column(name = "id")
	private Long id;

	@Column(name = "value")
	private String value;
	@Column(name = "label")
	private String label;

	public Option(String value, String label) {
		this.value = value;
		this.label = label;
	}

	public Option() {
		// TODO Auto-generated constructor stub
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

	public String getLabel() {
		return label;
	}

	public void setLabel(String label) {
		this.label = label;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
}
