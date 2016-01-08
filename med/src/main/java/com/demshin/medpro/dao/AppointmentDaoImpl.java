package com.demshin.medpro.dao;

import java.util.Calendar;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TemporalType;
import javax.persistence.TypedQuery;

import org.joda.time.DateTime;
import org.joda.time.LocalDate;
import org.springframework.stereotype.Repository;

import com.demshin.medpro.entities.Appointment;

@Repository
public class AppointmentDaoImpl implements AppointmentDao {

	@PersistenceContext
	EntityManager em;

	@Override
	public List<Appointment> getAllByDoctorAndClinic(Long doctor_id, Long clinic_id) {
		TypedQuery<Appointment> query = em.createQuery(
				"select v from Appointment v join v.clinic vc join v.doctor vd where vc.clinic_id=:clinic_id and vd.doctor_id=:doctor_id",
				Appointment.class);
		query.setParameter("doctor_id", doctor_id);
		query.setParameter("clinic_id", clinic_id);
		return query.getResultList();
	}

	@Override
	public Appointment create(Appointment appointment) {
		em.persist(appointment);
		return appointment;
	}

	@Override
	public List<Appointment> getByDoctorClinicMonth(Long doctor_id, Long clinic_id, int monthNumber) {
		TypedQuery<Appointment> query = em.createQuery(
				"select v from Appointment v join v.clinic vc join v.doctor vd where vc.clinic_id=:clinic_id and vd.doctor_id=:doctor_id and v.startTime between :startDate and :endDate",
				Appointment.class);
		int year = Calendar.getInstance().get(Calendar.YEAR);
		int currentMonth = Calendar.getInstance().get(Calendar.MONTH);
		if (currentMonth > monthNumber) {
			year++;
		}
		int daysOfMonth = daysOfMonth(year, monthNumber);
		LocalDate startDate = new LocalDate(year, monthNumber, 1);
		LocalDate endDate = new LocalDate(year, monthNumber, daysOfMonth);
		query.setParameter("doctor_id", doctor_id);
		query.setParameter("clinic_id", clinic_id);
		query.setParameter("startDate", startDate.toDate(), TemporalType.DATE);
		query.setParameter("endDate", endDate.toDate(), TemporalType.DATE);
		return query.getResultList();
	}

	private static int daysOfMonth(int year, int month) {

		DateTime dateTime = new DateTime(year, month, 14, 12, 0, 0, 000);
		return dateTime.dayOfMonth().getMaximumValue();
	}
	
}
