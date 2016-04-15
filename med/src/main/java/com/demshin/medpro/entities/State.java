package com.demshin.medpro.entities;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.demshin.medpro.util.StateType;

@Entity
@Table(name = "entitystate")
public class State {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "entitystate_id")
	private int entitystate_id;

	@Column(name = "TYPE", length = 15, unique = true, nullable = false)
	private String type = StateType.CREATED.getState();

	public State() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getState_id() {
		return entitystate_id;
	}

	public void setState_id(int entitystate_id) {
		this.entitystate_id = entitystate_id;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

}
