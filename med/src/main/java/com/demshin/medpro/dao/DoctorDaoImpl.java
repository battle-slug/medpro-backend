package com.demshin.medpro.dao;

import org.hibernate.Hibernate;
import org.springframework.stereotype.Repository;

import com.demshin.medpro.entities.Doctor;

@Repository
public class DoctorDaoImpl extends GenericDaoImpl<Doctor>implements DoctorDao {

	@Override
	public Object find(Object id) {
		Doctor doctor = this.em.find(Doctor.class, id);
		Hibernate.initialize(doctor.getReviews());
//		Hibernate.initialize(doctor.getSchedules());

		return doctor;
	}
}
