package com.demshin.medpro.entities;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.demshin.medpro.util.StateType;

@Entity
@Table(name = "state")
public class State implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "state_id")
	private int state_id;

	@Column(name = "TYPE", length = 15, unique = true, nullable = false)
	private String type = StateType.CREATED.getState();

	public State() {
		super();
		// TODO Auto-generated constructor stub
	}

	public State(String type) {
		super();
		this.type = type;
	}

	public int getState_id() {
		return state_id;
	}

	public void setState_id(int state_id) {
		this.state_id = state_id;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

}
