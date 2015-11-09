package com.demshin.medpro.entities;

import java.util.List;

public class Results {
	private long totalFound;
	private int currentPage;
	private int maxPage;
	private Speciality speciality;
	private List resultList;

	public Results() {
		super();
		// TODO Auto-generated constructor stub
	}

	public long getTotalFound() {
		return totalFound;
	}

	public void setTotalFound(long totalFound) {
		this.totalFound = totalFound;
	}

	public int getCurrentPage() {
		return currentPage;
	}

	public void setCurrentPage(int currentPage) {
		this.currentPage = currentPage;
	}

	public int getMaxPage() {
		return maxPage;
	}

	public void setMaxPage(int maxPage) {
		this.maxPage = maxPage;
	}

	public Speciality getSpeciality() {
		return speciality;
	}

	public void setSpeciality(Speciality speciality) {
		this.speciality = speciality;
	}

	public List getResultList() {
		return resultList;
	}

	public void setResultList(List resultList) {
		this.resultList = resultList;
	}

}
