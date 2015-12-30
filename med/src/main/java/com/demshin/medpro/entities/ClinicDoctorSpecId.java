package com.demshin.medpro.entities;

import java.io.Serializable;

import javax.persistence.Embeddable;

@Embeddable
public class ClinicDoctorSpecId implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Long clinic_id;
	private Long doctor_id;
	private Long speciality_id;

	public ClinicDoctorSpecId() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getClinic_id() {
		return clinic_id;
	}

	public void setClinic_id(Long clinic_id) {
		this.clinic_id = clinic_id;
	}

	public Long getDoctor_id() {
		return doctor_id;
	}

	public void setDoctor_id(Long doctor_id) {
		this.doctor_id = doctor_id;
	}

	public Long getSpeciality_id() {
		return speciality_id;
	}

	public void setSpeciality_id(Long speciality_id) {
		this.speciality_id = speciality_id;
	}
}
