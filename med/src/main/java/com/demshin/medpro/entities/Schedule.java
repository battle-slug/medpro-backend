package com.demshin.medpro.entities;

import java.util.Date;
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
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "schedule")
public class Schedule {

	@Id
	@Column(name = "schedule_id")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long schedule_id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "doctorProfile_id")
	private DoctorProfile doctorProfile;

	@Column(name = "created", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP", insertable = false, updatable = false)
	@Temporal(TemporalType.DATE)
	private Date created;

	@Column(name = "startingfrom")
	@Temporal(TemporalType.DATE)
	private Date startingFrom;

	@Column(name = "validity")
	@Temporal(TemporalType.DATE)
	private Date validity;

	@OneToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval=true)
	@JoinColumn(name = "schedule_id")
	@OrderBy("dayNumber ASC")
	private Set<Day> days = new HashSet<Day>();

	public Schedule() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Date getCreated() {
		return created;
	}

	public void setCreated(Date created) {
		this.created = created;
	}

	public Date getValidity() {
		return validity;
	}

	public void setValidity(Date validity) {
		this.validity = validity;
	}

	public Long getSchedule_id() {
		return schedule_id;
	}

	public void setSchedule_id(Long schedule_id) {
		this.schedule_id = schedule_id;
	}

	public Date getStartingFrom() {
		return startingFrom;
	}

	public void setStartingFrom(Date startingFrom) {
		this.startingFrom = startingFrom;
	}

	public List<Day> getDays() {
		List<Day> daysList = new LinkedList<Day>();
		daysList.addAll(this.days);
		return daysList;
	}

	public void setDays(List<Day> days) {
		this.days = new HashSet<Day>(days);
	}

	public DoctorProfile getDoctorProfile() {
		return doctorProfile;
	}

	public void setDoctorProfile(DoctorProfile doctorProfile) {
		this.doctorProfile = doctorProfile;
	}

}
