package com.demshin.medpro.dto;

import com.demshin.medpro.entities.Clinic;
import com.demshin.medpro.entities.User;

public class ClinicUserRegistrationDTO {
	Clinic clinic;
	User user;
	String obcervacoes;
	String recaptchaResponse;

	public Clinic getClinic() {
		return clinic;
	}

	public void setClinic(Clinic clinic) {
		this.clinic = clinic;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public String getObcervacoes() {
		return obcervacoes;
	}

	public void setObcervacoes(String obcervacoes) {
		this.obcervacoes = obcervacoes;
	}

	public String getRecaptchaResponse() {
		return recaptchaResponse;
	}

	public void setRecaptchaResponse(String recaptchaResponse) {
		this.recaptchaResponse = recaptchaResponse;
	}

	public ClinicUserRegistrationDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
}
