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
@Table(name = "dayinterval")
public class Interval implements Comparable<Interval> {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "dayinterval_id")
	private Long dayinterval_id;
	@Column(name = "start")
	private String start;
	@Column(name = "end")
	private String end;
	@Column(name = "length")
	private String length;
	@Column(name = "startBreak")
	private String startBreak;
	@Column(name = "endBreak")
	private String endBreak;
	@Column(name = "doctorprofile_id", insertable = false, updatable = false)
	private Long doctorprofile_id;
	
	@OneToMany(fetch=FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval=true)
	@JoinColumn(name="dayinterval_id")
	@OrderBy("start ASC")
	private List<Span> spans = new ArrayList<Span>();
	
	public Interval() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getDayinterval_id() {
		return dayinterval_id;
	}

	public void setDayinterval_id(Long dayinterval_id) {
		this.dayinterval_id = dayinterval_id;
	}

	

	public String getLength() {
		return length;
	}

	public void setLength(String length) {
		this.length = length;
	}

	public String getStartBreak() {
		return startBreak;
	}

	public void setStartBreak(String startBreak) {
		this.startBreak = startBreak;
	}

	public String getEndBreak() {
		return endBreak;
	}

	public void setEndBreak(String endBreak) {
		this.endBreak = endBreak;
	}

	public List<Span> getSpans() {
		return spans;
	}

	public void setSpans(List<Span> spans) {
		this.spans = spans;
	}

	public String getStart() {
		return start;
	}

	public void setStart(String start) {
		this.start = start;
	}

	public String getEnd() {
		return end;
	}

	public void setEnd(String end) {
		this.end = end;
	}

	public Long getDoctorprofile_id() {
		return doctorprofile_id;
	}

	public void setDoctorprofile_id(Long doctorprofile_id) {
		this.doctorprofile_id = doctorprofile_id;
	}

	@Override
	public int compareTo(Interval o) {
		return this.start.compareTo(o.start);
	}

	@Override
	public String toString() {
		return "Interval [dayinterval_id=" + dayinterval_id + ", start=" + start + ", end=" + end + ", length=" + length
				+ ", startBreak=" + startBreak + ", endBreak=" + endBreak + ", doctorprofile_id=" + doctorprofile_id
				+ ", spans=" + spans + "]";
	}
}