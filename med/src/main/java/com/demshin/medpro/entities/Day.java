package com.demshin.medpro.entities;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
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
@Table(name = "day")
public class Day implements Comparable<Day> {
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



	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + dayNumber;
		result = prime * result + ((day_id == null) ? 0 : day_id.hashCode());
		result = prime * result + ((intervals == null) ? 0 : intervals.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Day other = (Day) obj;
		if (dayNumber != other.dayNumber)
			return false;
		if (day_id == null) {
			if (other.day_id != null)
				return false;
		} else if (!day_id.equals(other.day_id))
			return false;
		if (intervals == null) {
			if (other.intervals != null)
				return false;
		} else if (!intervals.equals(other.intervals))
			return false;
		return true;
	}

	public List<Span> getSpans() {
		return spans;
	}

	public void setSpans(List<Span> spans) {
		this.spans = spans;
	}

	@Override
	public int compareTo(Day other) {
		if (dayNumber < other.getDayNumber()) {
			return -1;
		} else if (dayNumber > other.getDayNumber()) {
			return 1;
		} else {
			return 0;
		}
	}

	public List<Interval> getIntervals() {
		List<Interval> intervalsList = new LinkedList<Interval>();
		intervalsList.addAll(this.intervals);
		return intervalsList;
	}

	public void setIntervals(List<Interval> intervals) {
		this.intervals = new HashSet<Interval>(intervals);
	}

	@Override
	public String toString() {
		return "Day [day_id=" + day_id + ", dayNumber=" + dayNumber + ", intervals=" + intervals + ", spans=" + spans
				+ "]";
	}

}
