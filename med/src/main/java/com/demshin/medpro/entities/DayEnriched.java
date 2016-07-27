package com.demshin.medpro.entities;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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
import javax.persistence.Transient;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

@Entity
@Table(name = "dayenriched")
public class DayEnriched{
	@Id
	@Column(name = "day_id")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long day_id;

	@Column(name = "daynumber")
	private int dayNumber;

	@OneToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval = true)
	@JoinColumn(name = "day_id")
	@OrderBy("start ASC")
	private Set<Interval> intervals = new HashSet<>();

	@Transient
	@JsonSerialize
	@JsonDeserialize
	private List<Span> spans = new ArrayList<>();
	@Column(name = "doctorprofile_id")
	private Long doctorprofile_id;

	public Long getDoctorprofile_id() {
		return doctorprofile_id;
	}

	public void setDoctorprofile_id(Long doctorprofile_id) {
		this.doctorprofile_id = doctorprofile_id;
	}

	@Override
	public String toString() {
		return "DayEnriched [doctorprofile_id=" + doctorprofile_id + "]";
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

	public Set<Interval> getIntervals() {
		return intervals;
	}

	public void setIntervals(Set<Interval> intervals) {
		this.intervals = intervals;
	}

	public List<Span> getSpans() {
		return spans;
	}

	public void setSpans(List<Span> spans) {
		this.spans = spans;
	}

}
