package com.demshin.medpro.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;
import javax.persistence.TemporalType;
import javax.persistence.TypedQuery;

import org.joda.time.DateTime;
import org.joda.time.LocalDate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.demshin.medpro.entities.Appointment;

@Repository
public class AppointmentDaoImpl implements AppointmentDao {
	private static final Logger logger = LoggerFactory.getLogger(AppointmentDaoImpl.class);
	@PersistenceContext
	EntityManager em;

	@Override
	public Appointment save(Appointment appointment) {
		logger.info("Saving appointment: {}", appointment);
		appointment = em.merge(appointment);
		logger.info("Saved appointment, id: {}", appointment.getId());
		return appointment;
	}

	@Override
	public List<Appointment> getByDoctorProfileIdMonthYear(Long doctorProfileId, int monthNumber, int year) {
		logger.info("Found {} appointments for doctorProfileId {} and month {}", doctorProfileId, monthNumber);
		TypedQuery<Appointment> query = em.createQuery(
				"select v from Appointment v where v.doctorProfileId=:doctorProfileId and v.startTime between :startDate and :endDate",
				Appointment.class);

		int daysOfMonth = daysOfMonth(year, monthNumber);
		LocalDate startDate = new LocalDate(year, monthNumber, 1);
		LocalDate endDate = new LocalDate(year, monthNumber, daysOfMonth);
		query.setParameter("doctorProfileId", doctorProfileId);
		query.setParameter("startDate", startDate.toDate(), TemporalType.DATE);
		query.setParameter("endDate", endDate.toDate(), TemporalType.DATE);
		List<Appointment> appointments = new ArrayList<>();
		try {
			appointments = query.getResultList();
			logger.info("Found {} appointments for doctorProfileId {}", appointments.size(), doctorProfileId);
		} catch (NoResultException e) {
			logger.warn("No appointments found for doctorProfileId {}", doctorProfileId);
		}
		return appointments;
	}

	private static int daysOfMonth(int year, int month) {
		DateTime dateTime = new DateTime(year, month, 14, 12, 0, 0, 000);
		return dateTime.dayOfMonth().getMaximumValue();
	}

	@Override
	public List<Appointment> getByFilter(Long clinicId) {

		TypedQuery<Appointment> query = em.createQuery(
				"select v from Appointment v join v.doctorProfile vd join vd.clinic vdc where vdc.clinic_id=:clinicId",
				Appointment.class);
		query.setParameter("clinicId", clinicId);
		List<Appointment> appointments = new ArrayList<>();
		try {
			appointments = query.getResultList();
			logger.info("Found {} appointments for filter", appointments.size());
		} catch (NoResultException e) {
			logger.warn("No appointments found for filter");
		}
		return appointments;
	}

	@Override
	public Appointment get(Long id) {
		Appointment appointment = null;
		appointment = em.find(Appointment.class, id);
		if (appointment == null) {
			logger.info("Appointment with id {} not found, returning", id);
		} else {
			logger.info("Found appointment with id {}, returning", id);
		}
		return appointment;
	}

}
