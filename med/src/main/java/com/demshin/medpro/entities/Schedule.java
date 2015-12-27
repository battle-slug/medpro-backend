//package com.demshin.medpro.entities;
//
//import java.util.Date;
//import java.util.List;
//
//import javax.persistence.CascadeType;
//import javax.persistence.Column;
//import javax.persistence.EmbeddedId;
//import javax.persistence.Entity;
//import javax.persistence.FetchType;
//import javax.persistence.JoinColumn;
//import javax.persistence.JoinTable;
//import javax.persistence.OneToMany;
//import javax.persistence.Table;
//import javax.persistence.Temporal;
//import javax.persistence.TemporalType;
//
//@Entity
//@Table(name = "schedule")
//public class Schedule {
//
////	@EmbeddedId
////	ScheduleOwner owner;
//	
//	@Column(name="vacation")
//	private Long vacation;
//
//	@Column(name = "created", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP", insertable = false, updatable = false)
//	@Temporal(TemporalType.TIMESTAMP)
//	private Date created;
//
//	@Column(name = "validity")
//	private Date validity;
//
////	@OneToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval = true)
////	@JoinColumn(name = "vacation", referencedColumnName="owner")
////	private List<Vacation> vacations;
//
////	@JoinTable(name = "schedule_weekodd", joinColumns = @JoinColumn(name = "schedule_id") , inverseJoinColumns = @JoinColumn(name = "day_id") )
////	@OneToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval = true)
////	private List<Day> weekOdd;
////
////	@JoinTable(name = "schedule_weekeven", joinColumns = @JoinColumn(name = "schedule_id") , inverseJoinColumns = @JoinColumn(name = "day_id") )
////	@OneToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval = true)
////	private List<Day> weekEven;
//
//	public Schedule() {
//		super();
//		// TODO Auto-generated constructor stub
//	}
//
//	public Date getCreated() {
//		return created;
//	}
//
//	public void setCreated(Date created) {
//		this.created = created;
//	}
//
//	public Date getValidity() {
//		return validity;
//	}
//
//	public void setValidity(Date validity) {
//		this.validity = validity;
//	}
//
////	public ScheduleOwner getOwner() {
////		return owner;
////	}
////
////	public void setOwner(ScheduleOwner owner) {
////		this.owner = owner;
////	}
//
//	public Long getVacation() {
//		return vacation;
//	}
//
//	public void setVacation(Long vacation) {
//		this.vacation = vacation;
//	}
//
//
////	public List<Vacation> getVacations() {
////		return vacations;
////	}
////
////	public void setVacations(List<Vacation> vacations) {
////		this.vacations = vacations;
////	}
////
////	public List<Day> getWeekOdd() {
////		return weekOdd;
////	}
////
////	public void setWeekOdd(List<Day> weekOdd) {
////		this.weekOdd = weekOdd;
////	}
////
////	public List<Day> getWeekEven() {
////		return weekEven;
////	}
////
////	public void setWeekEven(List<Day> weekEven) {
////		this.weekEven = weekEven;
////	}
//
//}
