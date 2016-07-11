package com.demshin.medpro.dao;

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
	public List<Appointment> getAllByDoctorProfileId(Long doctorProfileId) {
		TypedQuery<Appointment> query = em.createQuery(
				"select v from Appointment v where v.doctorprofile_id=:doctorprofile_id",
				Appointment.class);
		query.setParameter("doctorprofile_id", doctorProfileId);
		return query.getResultList();
	}

	@Override
	public Appointment create(Appointment appointment) {
		em.persist(appointment);
		System.out.println("Appointment persisted");
		return appointment;
	}

	@Override
	public List<Appointment> getByDoctorProfileIdMonthYear(Long doctorProfileId, int monthNumber, int year) {
		TypedQuery<Appointment> query = em.createQuery(
				"select v from Appointment v where v.doctorprofile_id=:doctorProfileId and v.startTime between :startDate and :endDate",
				Appointment.class);

		int daysOfMonth = daysOfMonth(year, monthNumber);
		LocalDate startDate = new LocalDate(year, monthNumber, 1);
		LocalDate endDate = new LocalDate(year, monthNumber, daysOfMonth);
		query.setParameter("doctorProfileId", doctorProfileId);
		query.setParameter("startDate", startDate.toDate(), TemporalType.DATE);
		query.setParameter("endDate", endDate.toDate(), TemporalType.DATE);
		return query.getResultList();
	}

	private static int daysOfMonth(int year, int month) {
		DateTime dateTime = new DateTime(year, month, 14, 12, 0, 0, 000);
		return dateTime.dayOfMonth().getMaximumValue();
	}
	
}
