package com.demshin.medpro.util;

public enum StateType {

	ACTIVE("ACTIVE"), INACTIVE("inactive"), DELETED("deleted"), LOCKED("locked"), ON_APPROVAL("onapproval"), CREATED("created");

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
