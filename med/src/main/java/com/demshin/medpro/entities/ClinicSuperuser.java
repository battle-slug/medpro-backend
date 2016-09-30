package com.demshin.medpro.entities;

import java.util.Date;

public class ClinicSuperuser {

	private static final long serialVersionUID = 1L;

	private Long clinic_id;

	private String commercial_name;

	private Date created;

	private String createdBy;

	private Date changed;

	private User changedBy;

	private String accountType;

	private String regions;

	private String state;

	public Long getClinic_id() {
		return clinic_id;
	}

	public void setClinic_id(Long clinic_id) {
		this.clinic_id = clinic_id;
	}

	public String getCommercial_name() {
		return commercial_name;
	}

	public void setCommercial_name(String commercial_name) {
		this.commercial_name = commercial_name;
	}

	public Date getCreated() {
		return created;
	}

	public void setCreated(Date created) {
		this.created = created;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public Date getChanged() {
		return changed;
	}

	public void setChanged(Date changed) {
		this.changed = changed;
	}

	public User getChangedBy() {
		return changedBy;
	}

	public void setChangedBy(User changedBy) {
		this.changedBy = changedBy;
	}

	public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public String getRegions() {
		return regions;
	}

	public void setRegions(String regions) {
		this.regions = regions;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public ClinicSuperuser() {
	}
}
