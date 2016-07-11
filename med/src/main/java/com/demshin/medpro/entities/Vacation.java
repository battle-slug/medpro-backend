package com.demshin.medpro.entities;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "vacation")
public class Vacation implements Comparable<Vacation> {

	@Id
	@Column(name = "vacation_id")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long vacation_id;

	@Column(name = "startingdate")
	@Temporal(TemporalType.TIMESTAMP)
	private Date startingdate;

	@Column(name = "endingdate")
	@Temporal(TemporalType.TIMESTAMP)
	private Date endingdate;
	
	@Column(name = "doctorprofile_id", insertable = false, updatable = false)
	private Long doctorprofile_id;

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

	public Date getStartingdate() {
		return startingdate;
	}

	public void setStartingdate(Date startingdate) {
		this.startingdate = startingdate;
	}

	public Date getEndingdate() {
		return endingdate;
	}

	public void setEndingdate(Date endingdate) {
		this.endingdate = endingdate;
	}

	@Override
	public int compareTo(Vacation o) {
		return this.startingdate.compareTo(o.startingdate);
	}

	public Long getDoctorprofile_id() {
		return doctorprofile_id;
	}

	public void setDoctorprofile_id(Long doctorprofile_id) {
		this.doctorprofile_id = doctorprofile_id;
	}

}
