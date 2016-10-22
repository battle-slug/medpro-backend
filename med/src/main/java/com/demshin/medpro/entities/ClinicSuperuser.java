package com.demshin.medpro.entities;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "superuserclinic")
public class ClinicSuperuser implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@Column(name = "clinic_id")
	private Long clinic_id;
	@Column(name = "commercial_name")
	private String commercial_name;
	@Column(name = "created")
	@Temporal(TemporalType.TIMESTAMP)
	private Date created;
	@Column(name = "createdbyuser")
	private String createdBy;
	@Column(name = "changed")
	@Temporal(TemporalType.TIMESTAMP)
	private Date changed;
	@Column(name = "changedbyuser")
	private String changedBy;
	@Column(name = "clinicsuser")
	private String clinicsUser;
	@Column(name = "accounttype_id")
	private long accountTypeId;
	@Column(name = "regions")
	private String regions;
	@Column(name = "state")
	private String state;
	@Column(name = "lastlogin")
	@Temporal(TemporalType.TIMESTAMP)
	private Date lastLogin;
	@Column(name = "editedProfile")
	private Boolean editedProfile;
	@Column(name = "inactivefor10days")
	private Boolean inactivefor10days;
	@Column(name = "visitedProfile")
	private Boolean visitedProfile;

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

	public long getAccountTypeId() {
		return accountTypeId;
	}

	public void setAccountTypeId(long accountTypeId) {
		this.accountTypeId = accountTypeId;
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

	public String getChangedBy() {
		return changedBy;
	}

	public void setChangedBy(String changedBy) {
		this.changedBy = changedBy;
	}

	public Date getLastLogin() {
		return lastLogin;
	}

	public void setLastLogin(Date lastLogin) {
		this.lastLogin = lastLogin;
	}

	public Boolean getEditedProfile() {
		return editedProfile;
	}

	public void setEditedProfile(Boolean editedProfile) {
		this.editedProfile = editedProfile;
	}

	public Boolean getInactivefor10days() {
		return inactivefor10days;
	}

	public void setInactivefor10days(Boolean inactivefor10days) {
		this.inactivefor10days = inactivefor10days;
	}

	public String getClinicsUser() {
		return clinicsUser;
	}

	public void setClinicsUser(String clinicsUser) {
		this.clinicsUser = clinicsUser;
	}

	public Boolean getVisitedProfile() {
		return visitedProfile;
	}

	public void setVisitedProfile(Boolean visitedProfile) {
		this.visitedProfile = visitedProfile;
	}
}
