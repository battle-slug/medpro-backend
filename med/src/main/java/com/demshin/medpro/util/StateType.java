package com.demshin.medpro.util;

public enum StateType {

	ACTIVE("Active"), INACTIVE("Inactive"), DELETED("Deleted"), LOCKED("Locked"), ON_APPROVAL("On approval"), CREATED("Created");

	private String state;

	private StateType(final String state) {
		this.state = state;
	}

	public String getState() {
		return this.state;
	}

	@Override
	public String toString() {
		return this.state;
	}

	public String getName() {
		return this.name();
	}

}
