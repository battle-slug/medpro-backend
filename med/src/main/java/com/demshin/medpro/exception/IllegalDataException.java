package com.demshin.medpro.exception;

import java.util.ArrayList;
import java.util.List;

public class IllegalDataException extends Exception {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private List<String> causes = new ArrayList<String>();

	public IllegalDataException(String string) {
		causes.add(string);
	}

	public IllegalDataException() {
		// TODO Auto-generated constructor stub
	}

	public void addCause(String cause) {
		causes.add(cause);
	}

	public List<String> getCauses() {
		return causes;
	}

	public void setCauses(List<String> causes) {
		this.causes = causes;
	}

	public void addCauses(List<String> causes) {
		causes.addAll(causes);
	}
}
