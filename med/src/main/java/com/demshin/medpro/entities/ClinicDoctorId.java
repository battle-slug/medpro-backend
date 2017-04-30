package com.demshin.medpro.entities;

import java.io.Serializable;

import javax.persistence.Embeddable;

@Embeddable
public class ClinicDoctorId implements Serializable {
	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || getClass() != o.getClass()) return false;

		ClinicDoctorId that = (ClinicDoctorId) o;

		if (clinic_id != null ? !clinic_id.equals(that.clinic_id) : that.clinic_id != null) return false;
		return doctor_id != null ? doctor_id.equals(that.doctor_id) : that.doctor_id == null;
	}

	@Override
	public int hashCode() {
		int result = clinic_id != null ? clinic_id.hashCode() : 0;
		result = 31 * result + (doctor_id != null ? doctor_id.hashCode() : 0);
		return result;
	}

	private static final long serialVersionUID = 1L;
	private Long clinic_id;
	private Long doctor_id;

	public ClinicDoctorId() {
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
}
