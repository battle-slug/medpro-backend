package com.demshin.medpro.dto;

public class UserDTO {

	private Long user_id;

	private String passwordNew;
	
	private String passwordNewRepeat;

	private String email;

	private String emailRepeat;

	private String currentPassword;
	
	private Boolean invitationEmailSent;

	public String getRecaptchaResponse() {
		return recaptchaResponse;
	}

	public void setRecaptchaResponse(String recaptchaResponse) {
		this.recaptchaResponse = recaptchaResponse;
	}

	private String recaptchaResponse;

	public UserDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getUser_id() {
		return user_id;
	}

	public void setUser_id(Long user_id) {
		this.user_id = user_id;
	}


	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getCurrentPassword() {
		return currentPassword;
	}

	public void setCurrentPassword(String currentPassword) {
		this.currentPassword = currentPassword;
	}

	public String getEmailRepeat() {
		return emailRepeat;
	}

	public void setEmailRepeat(String emailRepeat) {
		this.emailRepeat = emailRepeat;
	}

	public String getPasswordNew() {
		return passwordNew;
	}

	public void setPasswordNew(String passwordNew) {
		this.passwordNew = passwordNew;
	}

	public String getPasswordNewRepeat() {
		return passwordNewRepeat;
	}

	public void setPasswordNewRepeat(String passwordNewRepeat) {
		this.passwordNewRepeat = passwordNewRepeat;
	}

	public Boolean getInvitationEmailSent() {
		return invitationEmailSent;
	}

	public void setInvitationEmailSent(Boolean invitationEmailSent) {
		this.invitationEmailSent = invitationEmailSent;
	}

}
