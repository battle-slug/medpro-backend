package com.demshin.medpro.entities;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.springframework.security.core.CredentialsContainer;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.demshin.medpro.util.StateType;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

@Entity
@Table(name = "user")
public class User implements UserDetails, CredentialsContainer {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	@Column(name = "user_id")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long user_id;
	@Column(name = "created", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP", insertable = false, updatable = false)
	@Temporal(TemporalType.TIMESTAMP)
	private Date created;
	@Column(name = "lastlogin", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
	@Temporal(TemporalType.TIMESTAMP)
	private Date lastLogin;
	@Column(name = "username", unique = true)
	private String username;
	@Column(name = "password")
	private String password;
	@Column(name = "email")
	private String email;

	@Column(name = "invitation_email_sent", columnDefinition = "boolean default false")
	private Boolean invitationEmailSent;
	
	@Transient
	@JsonSerialize
	@JsonDeserialize
	private String currentPassword;
	
	@Transient
	@JsonSerialize
	@JsonDeserialize
	private String newPassword;
	
	
	@ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
	@JoinTable(name = "user_state", joinColumns = { @JoinColumn(name = "user_id") }, inverseJoinColumns = {
			@JoinColumn(name = "state_id") })
	private State state;
	@Column(name = "clinic_id", insertable = false, updatable = false)
	private Long clinic_id;
	@OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.MERGE)
	@JoinColumn(name = "clinic_id")
	private Clinic clinic;

	@ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
	@JoinTable(name = "user_userprofile", joinColumns = { @JoinColumn(name = "user_id") }, inverseJoinColumns = {
			@JoinColumn(name = "userprofile_id") })
	private Set<UserProfile> userProfiles = new HashSet<UserProfile>();

	@Column(name = "login_attempts", nullable = false, columnDefinition="int(1) default 0")
	private Integer loginFailedAttempts = 0;

	@Column(name = "lastFailingAttempt", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
	@Temporal(TemporalType.TIMESTAMP)
	private Date lastFailingAttempt;

	public Date getLastFailingAttempt() {
		return lastFailingAttempt;
	}

	public void setLastFailingAttempt(Date lastFailingAttempt) {
		this.lastFailingAttempt = lastFailingAttempt;
	}

	public Integer getLoginFailedAttempts() {
		return loginFailedAttempts;
	}

	public void setLoginFailedAttempts(Integer loginFailedAttempts) {
		this.loginFailedAttempts = loginFailedAttempts;
	}

	public User() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getUser_id() {
		return user_id;
	}

	public void setUser_id(Long user_id) {
		this.user_id = user_id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Long getClinic_id() {
		return clinic_id;
	}

	public void setClinic_id(Long clinic_id) {
		this.clinic_id = clinic_id;
	}

	public Clinic getClinic() {
		return clinic;
	}

	public void setClinic(Clinic clinic) {
		this.clinic = clinic;
	}

	public Date getCreated() {
		return created;
	}

	public void setCreated(Date created) {
		this.created = created;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((user_id == null) ? 0 : user_id.hashCode());
		result = prime * result + ((username == null) ? 0 : username.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		User other = (User) obj;
		if (email == null) {
			if (other.email != null)
				return false;
		} else if (!email.equals(other.email))
			return false;
		if (user_id == null) {
			if (other.user_id != null)
				return false;
		} else if (!user_id.equals(other.user_id))
			return false;
		if (username == null) {
			if (other.username != null)
				return false;
		} else if (!username.equals(other.username))
			return false;
		return true;
	}

	public Set<UserProfile> getUserProfiles() {
		return userProfiles;
	}

	public void setUserProfiles(Set<UserProfile> userProfiles) {
		this.userProfiles = userProfiles;
	}

	@Override
	public String toString() {
		return "User [user_id=" + user_id + ", created=" + created + ", username=" + username + ", password=" + password
				+ ", email=" + email + ", state=" + state + ", clinic_id=" + clinic_id + ", clinic=" + clinic
				+ ", userProfiles=" + userProfiles + "]";
	}

	public State getState() {
		return state;
	}

	public void setState(State state) {
		this.state = state;
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		List<GrantedAuthority> authorities = new ArrayList<GrantedAuthority>();

		for (UserProfile userProfile : getUserProfiles()) {

			authorities.add(new SimpleGrantedAuthority("ROLE_" + userProfile.getType()));
		}

		return authorities;
	}

	@Override
	public boolean isAccountNonExpired() {
		if (StateType.ACTIVE.getName().equals(state.getType())) {
			return true;
		};
		return false;
	}

	@Override
	public boolean isAccountNonLocked() {
		if (StateType.ACTIVE.getName().equals(state.getType())) {
			return true;
		};
		return false;
	}

	@Override
	public boolean isCredentialsNonExpired() {
		if (StateType.ACTIVE.getName().equals(state.getType())) {
			return true;
		};
		return false;
	}

	@Override
	public boolean isEnabled() {
		if (StateType.ACTIVE.getName().equals(state.getType())) {
			return true;
		};
		return false;
	}

	@Override
	public void eraseCredentials() {
		password = null;
	}

	public String getCurrentPassword() {
		return currentPassword;
	}

	public void setCurrentPassword(String currentPassword) {
		this.currentPassword = currentPassword;
	}

	public String getNewPassword() {
		return newPassword;
	}

	public void setNewPassword(String newPassword) {
		this.newPassword = newPassword;
	}

	public Date getLastLogin() {
		return lastLogin;
	}


	public Boolean getInvitationEmailSent() {
		return invitationEmailSent;
	}

	public void setInvitationEmailSent(Boolean invitationEmailSent) {
		this.invitationEmailSent = invitationEmailSent;
	}

	public void setLastLogin(Date lastLogin) {
		this.lastLogin = lastLogin;
	}



}
