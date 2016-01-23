package com.demshin.medpro.entities;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
import javax.persistence.Table;

@Entity
@Table(name = "day")
public class Day {
	@Id
	@Column(name = "day_id")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long day_id;

	@Column(name = "daynumber")
	private int dayNumber;

	@OneToMany(fetch=FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval=true)
	@JoinColumn(name="day_id")
	@OrderBy("start ASC")
	private List<Span> spans = new ArrayList<Span>();

	public Day() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getDay_id() {
		return day_id;
	}

	public void setDay_id(Long day_id) {
		this.day_id = day_id;
	}

	public int getDayNumber() {
		return dayNumber;
	}

	public void setDayNumber(int dayNumber) {
		this.dayNumber = dayNumber;
	}

	public List<Span> getSpans() {
		return spans;
	}

	public void setSpans(List<Span> spans) {
		this.spans = spans;
	}
}
