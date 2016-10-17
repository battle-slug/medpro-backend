package com.demshin.medpro.util;

public enum AccountTypeEnum {
	FREE("FREE"), BASIC("BASIC"), ADVANCED("ADVANCED"), PRO("PRO");

	private String type;

	private AccountTypeEnum(final String type) {
		this.type = type;
	}

	public String getType() {
		return this.type;
	}

	@Override
	public String toString() {
		return this.type;
	}

	public String getName() {
		return this.name();
	}
}
