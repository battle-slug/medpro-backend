package com.demshin.medpro.entities;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "vacation")
public class Vacation {

	@Id
	@Column(name = "vacation_id")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long vacation_id;

	@Column(name = "start")
	private Date start;

	@Column(name = "end")
	private Date end;

	public Vacation() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getVacation_id() {
		return vacation_id;
	}

	public void setVacation_id(Long vacation_id) {
		this.vacation_id = vacation_id;
	}

	public Date getStart() {
		return start;
	}

	public void setStart(Date start) {
		this.start = start;
	}

	public Date getEnd() {
		return end;
	}

	public void setEnd(Date end) {
		this.end = end;
	}

	public Vacation(Date start, Date end) {
		super();
		this.start = start;
		this.end = end;
	}
}
