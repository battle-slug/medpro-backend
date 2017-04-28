package com.demshin.medpro.dao;

import java.math.BigInteger;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.NonUniqueResultException;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.persistence.TemporalType;
import javax.persistence.TypedQuery;

import com.google.common.base.Strings;
import org.joda.time.DateTime;
import org.joda.time.LocalDate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.demshin.medpro.entities.Appointment;
import com.demshin.medpro.entities.AppointmentShort;
import com.demshin.medpro.util.Constants;
import com.demshin.medpro.util.SqlQueries;

@Repository
public class AppointmentDaoImpl implements AppointmentDao {
    private static final Logger logger = LoggerFactory.getLogger(AppointmentDaoImpl.class);

    private static DateFormat DATE_FORMAT_BEGINNING = new SimpleDateFormat("yyyy-MM-dd");
    private static DateFormat DATE_FORMAT_END = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    private static String END_OF_THE_DAY = "%s 23:59:59";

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
    public List<Appointment> getByDoctorProfileIdMonthYear(Long doctorProfileId, int monthNumber,
                                                           int year) {
        logger.info("Found {} appointments for doctorProfileId {} and month {}", doctorProfileId,
                monthNumber);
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
            logger.info("Found {} appointments for doctorProfileId {}", appointments.size(),
                    doctorProfileId);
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

    @Override
    public List<AppointmentShort> getByFilter(Map<String, Object> params) {
        logger.info("Getting appointments for filter {}", params.toString());
        final StringBuilder queryString = new StringBuilder();

        Long speciality_id = (Long) params.get(Constants.PARAM_SPECIALITY_ID);
        if (speciality_id != null) {
            queryString.append(SqlQueries.APPOINTMENTS_BY_SPECIALITY_AND_OTHERS);
        } else {
            queryString.append(SqlQueries.APPOINTMENTS_BY_ALL_BUT_SPECIALITY);
        }
        Integer pageSize = (Integer) params.remove(Constants.PARAM_PAGE_SIZE);
        Integer pageNumber = (Integer) params.remove(Constants.PARAM_PAGE_NUMBER);
        String order = (String) params.remove(Constants.PARAM_ORDER_BY);
        String beginning = (String) params.remove(Constants.PARAM_BEGINNING);
        String end = (String) params.remove(Constants.PARAM_END);


        queryString.append(GenericDaoImpl.getQueryParams(params, "", SqlQueries.WHERE));

        if (!Strings.isNullOrEmpty(beginning) && !Constants.ALL.equals(beginning)) {
            queryString.append(" and ").append(SqlQueries.APPOINTMENTS_START_DATE_CLAUSE);
        }

        if (!Strings.isNullOrEmpty(end) && !Constants.ALL.equals(end)) {
            queryString.append(" and ").append(SqlQueries.APPOINTMENTS_END_DATE_CLAUSE);
        }
        if (order.equals("date")) {
            queryString.append(" order by starttime asc");
        } else if (order.equals("doctor")) {
            queryString.append(" order by doctorname asc");
        } else if (order.equals("patient")) {
            queryString.append(" order by patientname asc");
        } else if (order.equals("phone")) {
            queryString.append(" order by patientphone asc");
        }

        Query query = em.createNativeQuery(queryString.toString(), AppointmentShort.class);

        for (String parameterName : params.keySet()) {
            query.setParameter(parameterName, params.get(parameterName));
        }

        if (!Strings.isNullOrEmpty(beginning) && !Constants.ALL.equals(beginning)) {
            Calendar cal = Calendar.getInstance();
            try {
                cal.setTime(DATE_FORMAT_BEGINNING.parse(beginning));
            } catch (ParseException e) {
                logger.error("Start date {} for filter cannot be parsed.", beginning);
                e.printStackTrace();
            }
            query.setParameter("startDate", cal, TemporalType.DATE);
        }

        if (!Strings.isNullOrEmpty(end) && !Constants.ALL.equals(end)) {
            Calendar cal = Calendar.getInstance();
            try {
                cal.setTime(DATE_FORMAT_END.parse(String.format(END_OF_THE_DAY, end)));
            } catch (ParseException e) {
                logger.error("End date {} for filter cannot be parsed.", end);
                e.printStackTrace();
            }
            query.setParameter("endDate", cal, TemporalType.DATE);
        }

        if (pageSize != null && pageNumber != null) {
            int startRow = pageSize * (pageNumber - 1);
            query.setFirstResult(startRow);
            query.setMaxResults(pageSize);
        }
        List<AppointmentShort> appointments = new ArrayList<>();
        try {
            appointments = query.getResultList();
            logger.info("Found {} appointments for filter", appointments.size());
        } catch (NoResultException e) {
            logger.info("No appointments found for filter");
        }
        return appointments;
    }

    @Override
    public int getCountByFilter(Map<String, Object> params) {
        logger.info("Getting count of appointments for filter {}", params.toString());
        final StringBuilder queryString = new StringBuilder();

        Long speciality_id = (Long) params.get(Constants.PARAM_SPECIALITY_ID);
        if (speciality_id != null) {
            queryString.append(SqlQueries.COUNT_APPOINTMENTS_BY_SPECIALITY_AND_OTHERS);
        } else {
            queryString.append(SqlQueries.COUNT_APPOINTMENTS_BY_ALL_BUT_SPECIALITY);
        }
        params.remove(Constants.PARAM_PAGE_SIZE);
        params.remove(Constants.PARAM_PAGE_NUMBER);
        params.remove(Constants.PARAM_ORDER_BY);
        String beginning = (String) params.remove(Constants.PARAM_BEGINNING);
        String end = (String) params.remove(Constants.PARAM_END);

        queryString.append(GenericDaoImpl.getQueryParams(params, "", SqlQueries.WHERE));
        if (!Strings.isNullOrEmpty(beginning) && !Constants.ALL.equals(beginning)) {
            queryString.append(" and ").append(SqlQueries.APPOINTMENTS_START_DATE_CLAUSE);
        }

        if (!Strings.isNullOrEmpty(end) && !Constants.ALL.equals(end)) {
            queryString.append(" and ").append(SqlQueries.APPOINTMENTS_END_DATE_CLAUSE);
        }

        Query query = em.createNativeQuery(queryString.toString());

        for (String parameterName : params.keySet()) {
            query.setParameter(parameterName, params.get(parameterName));
        }

        if (!Strings.isNullOrEmpty(beginning) && !Constants.ALL.equals(beginning)) {
            Calendar cal = Calendar.getInstance();
            try {
                cal.setTime(DATE_FORMAT_BEGINNING.parse(beginning));
            } catch (ParseException e) {
                logger.error("Start date {} for filter cannot be parsed.", beginning);
                e.printStackTrace();
            }
            query.setParameter("startDate", cal, TemporalType.DATE);
        }

        if (!Strings.isNullOrEmpty(end) && !Constants.ALL.equals(end)) {
            Calendar cal = Calendar.getInstance();
            try {
                cal.setTime(DATE_FORMAT_END.parse(String.format(END_OF_THE_DAY, end)));
            } catch (ParseException e) {
                logger.error("End date {} for filter cannot be parsed.", end);
                e.printStackTrace();
            }
            query.setParameter("endDate", cal, TemporalType.DATE);
        }

        BigInteger count = BigInteger.valueOf(0L);
        try {
            count = (BigInteger) query.getSingleResult();
            logger.info("Found {} appointments for filter.", count);
        } catch (NoResultException | NonUniqueResultException e) {
            logger.info("Error, wrong number of rows found.");
        }
        return count.intValue();
    }

    @Override
    public long getClinicIdForAppointment(Long id) {
        logger.info("Getting clinic id of appointment {}", id);

        Query query = em.createNativeQuery(SqlQueries.CLINIC_ID_BY_APPOINTMENT);
        if (id != null) {
            query.setParameter(Constants.PARAM_APPOINTMENT_ID, id);
        }

        long clinicId = 0L;
        try {
            BigInteger result = (BigInteger) query.getSingleResult();
            clinicId = result.longValue();
            logger.info("Found clinic id {} for appointment {}.", clinicId, id);
        } catch (NoResultException | NonUniqueResultException e) {
            logger.info("Error, wrong number of rows found.");
        }
        return clinicId;
    }

}
