package com.demshin.medpro.entities;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.demshin.medpro.util.UserProfileType;

@Entity
@Table(name = "userprofile")
public class UserProfile implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "userprofile_id")
	private int userprofile_id;

	@Column(name = "TYPE", length = 15, unique = true, nullable = false)
	private String type = UserProfileType.CLINIC.getUserProfileType();

	public UserProfile() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getUserprofile_id() {
		return userprofile_id;
	}

	public void setUserprofile_id(int userprofile_id) {
		this.userprofile_id = userprofile_id;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

}
