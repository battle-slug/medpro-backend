//package com.demshin.medpro.entities;
//
//import java.io.Serializable;
//
//import javax.persistence.CascadeType;
//import javax.persistence.Embeddable;
//import javax.persistence.ManyToOne;
//import javax.persistence.MapsId;
//
//@Embeddable
//public class PriceOwner implements Serializable {
//	/**
//	 * 
//	 */
//	private static final long serialVersionUID = 1L;
//
//	@MapsId("clinic_id")
//	@ManyToOne(cascade = CascadeType.ALL)
//	Clinic clinic;
//
//	@MapsId("doctor_id")
//	@ManyToOne(cascade = CascadeType.ALL)
//	Doctor doctor;
//
//	public PriceOwner() {
//		super();
//		// TODO Auto-generated constructor stub
//	}
//
//	public Clinic getClinic() {
//		return clinic;
//	}
//
//	public void setClinic(Clinic clinic) {
//		this.clinic = clinic;
//	}
//
//	public Doctor getDoctor() {
//		return doctor;
//	}
//
//	public void setDoctor(Doctor doctor) {
//		this.doctor = doctor;
//	}
//
//}
