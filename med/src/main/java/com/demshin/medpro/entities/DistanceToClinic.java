package com.demshin.medpro.entities;

public class DistanceToClinic {
	private Long clinicId;
	private String clinicName;
	private String clinicAddress;
	private String distanceWalk;
	private String distanceCar;

	public Long getClinicId() {
		return clinicId;
	}

	public void setClinicId(Long clinicId) {
		this.clinicId = clinicId;
	}

	public String getClinicName() {
		return clinicName;
	}

	public void setClinicName(String clinicName) {
		this.clinicName = clinicName;
	}

	public String getDistanceWalk() {
		return distanceWalk;
	}

	public void setDistanceWalk(String distanceWalk) {
		this.distanceWalk = distanceWalk;
	}

	public String getDistanceCar() {
		return distanceCar;
	}

	public void setDistanceCar(String distanceCar) {
		this.distanceCar = distanceCar;
	}

	public DistanceToClinic() {
		super();
		// TODO Auto-generated constructor stub
	}
}
