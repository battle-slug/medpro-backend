package com.demshin.medpro.dto;

import com.demshin.medpro.entities.Clinic;
import com.demshin.medpro.entities.User;

public class ClinicUserDTO {
	Clinic clinic;
	UserDTO user;
	String obcervacoes;
	String recaptchaResponse;

	public Clinic getClinic() {
		return clinic;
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

	public ClinicUserDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public UserDTO getUser() {
		return user;
	}

	public void setUser(UserDTO user) {
		this.user = user;
	}

	public void setClinic(Clinic clinic) {
		this.clinic = clinic;
	}
}
