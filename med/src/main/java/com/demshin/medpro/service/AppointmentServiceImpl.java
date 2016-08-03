package com.demshin.medpro.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.transaction.Transactional;

import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import org.joda.time.LocalDate;
import org.joda.time.LocalTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demshin.medpro.dao.AppointmentDao;
import com.demshin.medpro.entities.Appointment;
import com.demshin.medpro.entities.Day;
import com.demshin.medpro.entities.DoctorProfile;
import com.demshin.medpro.entities.InsuranceCompany;
import com.demshin.medpro.entities.Span;
import com.demshin.medpro.exception.IllegalDataException;
import com.demshin.medpro.validation.ValidationService;

@Service
@Transactional
public class AppointmentServiceImpl implements AppointmentService {
	private static final Logger logger = LoggerFactory.getLogger(AppointmentServiceImpl.class);
	@Autowired
	AppointmentDao dao;
	@Autowired
	DoctorService doctorService;
	@Autowired
	ClinicService clinicService;
	@Autowired
	ScheduleService scheduleService;
	@Autowired
	DoctorProfileService doctorProfileService;
	@Autowired
	InsuranceCompanyService insuranceCompanyService;
	@Autowired
	ValidationService validationService;

	private boolean isDateTimeInScheduleAndFree(Long doctorProfileId, Date startDate, Date endDate, Long currentAppointmentId) {
		DateTime dt = new DateTime(startDate, DateTimeZone.UTC);
		DateTime dtend = new DateTime(endDate, DateTimeZone.UTC);
		LocalTime appTime = dt.toLocalTime();
		LocalTime appEndTime = dtend.toLocalTime();
		List<Day> schedule = scheduleService.getMonthSchedule(doctorProfileId.toString(), dt.getMonthOfYear(),
				dt.getYear(), currentAppointmentId);
		List<Span> spans = schedule.get(dt.getDayOfMonth() - 1).getSpans();
		Iterator<Span> spansI = spans.iterator();
		while (spansI.hasNext()) {
			Span span = spansI.next();
			LocalTime startTime = new LocalTime(span.getStart());
			if (startTime.equals(appTime)) {
				LocalTime endTime = new LocalTime(span.getEnd());
				if (endTime.equals(appEndTime))
					if (span.isBusy()) {
						return false;
					} else {
						return true;
					}
			}
		}
		return false;
	}

	@Override
	public List<Appointment> getByDoctorProfileMonth(String doctorProfileId, int monthNumber, int year) {
		if (doctorProfileId.matches("[0-9]+")) {
			Long doctor = Long.parseLong(doctorProfileId);
			return dao.getByDoctorProfileIdMonthYear(doctor, monthNumber, year);
		}
		return new ArrayList<Appointment>();
	}

	private List<String> validateAppointmentFields(Appointment appointment) {
		logger.info("Validating Appointment");
		List<String> errors = new ArrayList<>();
		errors.addAll(validationService.validateNotEmptyField(appointment.getDoctorProfileId(), "Doctor"));
		errors.addAll(validationService.validateNotEmptyField(appointment.getStartTime(), "Appointment time"));
		errors.addAll(validationService.validateNotEmptyField(appointment.getPatient().getBirthDate(), "Birth Date"));
		errors.addAll(validationService.validateNotEmptyField(appointment.getPatient().getAddress(), "Address"));
		errors.addAll(validationService.validateNotEmptyField(appointment.getPatient().getInsuranceNumber(),
				"Insurance number"));
		errors.addAll(validationService.validateEmail(appointment.getPatient().getEmail()));
		errors.addAll(validationService.validatePhone(appointment.getPatient().getPhone()));
		logger.info("Returning errors list size {} after validating Appointment}", errors.size());
		return errors;
	}

	@Override
	public Appointment create(Appointment appointment) throws IllegalDataException {
		Long doctorProfileId = appointment.getDoctorProfileId();
		DoctorProfile doctorProfile = doctorProfileService.get(doctorProfileId);
		List<String> errors = new ArrayList<>();
		if (doctorProfile == null) {
			errors.add(String.format("Doctor Profile not found with id: %s", doctorProfileId));
		}
		InsuranceCompany insuranceCompany = insuranceCompanyService.get(appointment.getInsuranceCompanyId());
		if (insuranceCompany == null) {
			errors.add(String.format("Insurance company not found with id: %s", appointment.getInsuranceCompanyId()));
		}
		if (!isDateTimeInScheduleAndFree(doctorProfileId, appointment.getStartTime(), appointment.getEndTime(), appointment.getId())) {
			errors.add("Chosen time is busy");
		}
		errors.addAll(validateAppointmentFields(appointment));
		if (!errors.isEmpty()) {
			logger.info("Found {} errors while validating appointmet {}", errors.size(), errors);
			IllegalDataException e = new IllegalDataException();
			e.addCauses(errors);
			throw e;
		}
		appointment.setDoctorProfile(doctorProfile);
		appointment.setInsuranceCompany(insuranceCompany);
		appointment = dao.save(appointment);
		logger.info("Created new appointmet, new id: {}", appointment.getId());
		return appointment;
	}

	@Override
	public List<Appointment> getByFilter(Long clinicId) {

		return dao.getByFilter(clinicId);
	}

	private List<Day> removeCurrentAppointmentTimeFromBusy(List<Day> calendar, DateTime startDateTime) {
		List<Span> spans = calendar.get(startDateTime.getDayOfMonth()-1).getSpans();
		LocalTime appTime = startDateTime.toLocalTime();
		for (Span span : spans) {
			LocalTime startTime = new LocalTime(span.getStart());
			if (startTime.equals(appTime)) {
				span.setBusy(false);
				break;
			}
		}

		return calendar;
	}

	@Override
	public Appointment get(Long id) {
		Appointment appointment = dao.get(id);
		if (appointment == null) {
			return appointment;
		}
		List<Day> currentCalendar = scheduleService.getMonthSchedule(
				appointment.getDoctorProfileId().toString(), new DateTime(appointment.getStartTime()).withZone(DateTimeZone.UTC).getMonthOfYear(),
				new DateTime(appointment.getStartTime()).withZone(DateTimeZone.UTC).getYear(), id);
		appointment.setCurrentCalendar(currentCalendar);
		return appointment;
	}

}
