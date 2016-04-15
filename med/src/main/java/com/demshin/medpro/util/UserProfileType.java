package com.demshin.medpro.util;

public enum UserProfileType {
	CLINIC("CLINIC"), DBA("DBA"), ADMIN("ADMIN");

	String userProfileType;

	private UserProfileType(String userProfileType) {
		this.userProfileType = userProfileType;
	}

	public String getUserProfileType() {
		return userProfileType;
	}

}
