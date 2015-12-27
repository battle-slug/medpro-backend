package com.demshin.medpro.entities;

import java.util.ArrayList;
import java.util.Collection;

public class Results {
	private long totalFound;
	private int currentPage;
	private int maxPage;
	private String specialityDescription;
	private Collection resultList;

	public Results() {
		super();
		this.totalFound = 0L;
		this.currentPage = 1;
		this.maxPage = 1;
		this.specialityDescription = "";
		this.resultList = new ArrayList();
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

	public String getSpecialityDescription() {
		return specialityDescription;
	}

	public void setSpecialityDescription(String specialityDescription) {
		this.specialityDescription = specialityDescription;
	}

	public Collection getResultList() {
		return resultList;
	}

	public void setResultList(Collection resultList) {
		this.resultList = resultList;
	}

}
