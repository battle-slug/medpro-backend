package com.demshin.medpro.entities;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "vacation")
public class Vacation {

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

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "clinic_id")
	private Clinic clinic;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "doctor_id")
	private Doctor doctor;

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

	public Clinic getClinic() {
		return clinic;
	}

	public void setClinic(Clinic clinic) {
		this.clinic = clinic;
	}

	public Doctor getDoctor() {
		return doctor;
	}

	public void setDoctor(Doctor doctor) {
		this.doctor = doctor;
	}

}
