package com.demshin.medpro.entities;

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
import javax.persistence.Table;

@Entity
@Table(name = "week")
public class Week {

	@Id
	@Column(name = "week_id")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long week_id;

	@Column(name = "weeknumber")
	private int weekNumber;

//	@OneToMany(fetch=FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval=true)
//	@JoinColumn(name="week_id")
//	private List<Day> days;

	public int getWeekNumber() {
		return weekNumber;
	}

	public void setWeekNumber(int weekNumber) {
		this.weekNumber = weekNumber;
	}

	public Week() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getWeek_id() {
		return week_id;
	}

	public void setWeek_id(Long week_id) {
		this.week_id = week_id;
	}

//	public List<Day> getDays() {
//		return days;
//	}
//
//	public void setDays(List<Day> days) {
//		this.days = days;
//	}

}
