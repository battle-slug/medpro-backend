package com.demshin.medpro.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;

import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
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
import com.demshin.medpro.entities.State;
import com.demshin.medpro.exception.IllegalDataException;
import com.demshin.medpro.util.Constants;
import com.demshin.medpro.util.StateType;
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
	@Autowired
	StateService stateService;

	private boolean isDateTimeInScheduleAndFree(Long doctorProfileId, Date startDate, Date endDate,
	        Long currentAppointmentId) {
		DateTime dt = new DateTime(startDate, DateTimeZone.UTC);
		DateTime dtend = new DateTime(endDate, DateTimeZone.UTC);
		LocalTime appTime = dt.toLocalTime();
		LocalTime appEndTime = dtend.toLocalTime();
		List<Day> schedule = scheduleService.getMonthSchedule(doctorProfileId.toString(),
		        dt.getMonthOfYear(), dt.getYear(), currentAppointmentId);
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
	public List<Appointment> getByDoctorProfileMonth(String doctorProfileId, int monthNumber,
	        int year) {
		if (doctorProfileId.matches("[0-9]+")) {
			Long doctor = Long.parseLong(doctorProfileId);
			return dao.getByDoctorProfileIdMonthYear(doctor, monthNumber, year);
		}
		return new ArrayList<Appointment>();
	}

	private List<String> validateAppointmentFields(Appointment appointment) {
		logger.info("Validating Appointment");
		List<String> errors = new ArrayList<>();
		errors.addAll(validationService.validateNotEmptyField(appointment.getStartTime(),
		        "Appointment time"));
		errors.addAll(validationService
		        .validateNotEmptyField(appointment.getPatient().getBirthDate(), "Birth Date"));
		errors.addAll(validationService.validateNotEmptyField(appointment.getPatient().getAddress(),
		        "Address"));
		errors.addAll(validationService.validateNotEmptyField(
		        appointment.getPatient().getInsuranceNumber(), "Insurance number"));
		errors.addAll(validationService.validateEmail(appointment.getPatient().getEmail()));
		errors.addAll(validationService.validatePhone(appointment.getPatient().getPhone()));
		logger.info("Returning errors list size {} after validating Appointment}", errors.size());
		return errors;
	}

	@Override
	public Appointment create(Appointment appointment) throws IllegalDataException {
		Long doctorProfileId = appointment.getDoctorProfileId();
		DoctorProfile doctorProfile = null;
		List<String> errors = new ArrayList<>();
		if (doctorProfileId == null) {
			Long doctorId = appointment.getDoctorId();
			Long clinicId = appointment.getClinicId();
			if (doctorId != null && clinicId != null) {
				doctorProfile = doctorProfileService.getByClinicIdDoctorId(clinicId, doctorId);
			} else {
				errors.add(
				        "Neither doctor profile ID nor combination doctor ID - clinic ID are correct.");
			}
		} else {
			doctorProfile = doctorProfileService.get(doctorProfileId);
		}

		if (doctorProfile == null) {
			errors.add(String.format("Doctor Profile not found with id: %s", doctorProfileId));
		} else {
			appointment.setDoctorProfile(doctorProfile);
			doctorProfileId = doctorProfile.getDoctorprofile_id();
		}
		InsuranceCompany insuranceCompany = null;
		if (appointment.getInsuranceCompanyId() != null) {
			insuranceCompany = insuranceCompanyService.get(appointment.getInsuranceCompanyId());
		}

		if (insuranceCompany == null) {
			errors.add(String.format("Insurance company not found with id: %s",
			        appointment.getInsuranceCompanyId()));
		}
		if (doctorProfileId != null && !isDateTimeInScheduleAndFree(doctorProfileId,
		        appointment.getStartTime(),
		        appointment.getEndTime(), appointment.getId())) {
			errors.add("Chosen time is busy");
		}
		errors.addAll(validateAppointmentFields(appointment));
		if (!errors.isEmpty()) {
			logger.info("Found {} errors while validating appointmet {}", errors.size(), errors);
			IllegalDataException e = new IllegalDataException();
			e.addCauses(errors);
			throw e;
		}
		State state = stateService.getByType(StateType.CREATED.getName());
		appointment.setState(state);
		appointment.setInsuranceCompany(insuranceCompany);
		appointment = dao.save(appointment);
		logger.info("Created new appointmet, new id: {}", appointment.getId());
		return appointment;
	}

	@Override
	public Map<String, Object> getByFilter(Long clinicId, Long doctorProfileId, Long patientId,
	        Long specialityId, String phone, String state, String orderBy, int pageNumber,
	        String beginning, String end) {
		Map params = new HashMap<String, Object>();

		if (clinicId > -1) {
			params.put(Constants.PARAM_CLINIC_ID, clinicId);
		}

		if (doctorProfileId > -1) {
			params.put(Constants.PARAM_DOCTOR_PROFILE_ID, doctorProfileId);
		}

		if (patientId > -1) {
			params.put(Constants.PARAM_PATIENT_ID, patientId);
		}

		if (specialityId > -1) {
			params.put(Constants.PARAM_SPECIALITY_ID, specialityId);
		}

		if (!phone.equals(Constants.ALL)) {
			params.put(Constants.PARAM_PATIENTPHONE, phone);
		}

		if (!state.equals(Constants.ALL)) {
			params.put(Constants.PARAM_STATE, state);
		}

		if (!beginning.equals(Constants.ALL) && !end.equals(Constants.ALL)) {
			params.put(Constants.PARAM_BEGINNING, beginning);
			params.put(Constants.PARAM_END, end);
		}

		params.put(Constants.PARAM_PAGE_NUMBER, pageNumber);
		params.put(Constants.PARAM_PAGE_SIZE, Constants.PAGE_SIZE);
		params.put(Constants.PARAM_ORDER_BY, orderBy);
		Map<String, Object> result = new HashMap<>();
		int counter = dao.getCountByFilter(new HashMap<String, Object>(params));
		int maxPage = (int) Math.ceil((counter / (double) Constants.PAGE_SIZE));
		result.put("maxPage", maxPage);
		result.put("resultSet", dao.getByFilter(params));
		result.put("currentPage", pageNumber);
		return result;
	}

	private List<Day> removeCurrentAppointmentTimeFromBusy(List<Day> calendar,
	        DateTime startDateTime) {
		List<Span> spans = calendar.get(startDateTime.getDayOfMonth() - 1).getSpans();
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
		        appointment.getDoctorProfileId().toString(),
		        new DateTime(appointment.getStartTime()).withZone(DateTimeZone.UTC)
		                .getMonthOfYear(),
		        new DateTime(appointment.getStartTime()).withZone(DateTimeZone.UTC).getYear(), id);
		appointment.setCurrentCalendar(currentCalendar);
		return appointment;
	}

	@Override
	public void cancel(Long appointmentId, Long currentClinicId, String username) {
		if (appointmentId != null) {
			logger.info("Marking as deleted Appointment with id {}", appointmentId);
			Appointment appointmentToDelete = dao.get(appointmentId);
			if (appointmentToDelete == null) {
				logger.info("Appointment with id {} not found, nothing to mark as deleted",
				        appointmentId);
			} else {
				Long doctorProfileId = appointmentToDelete.getDoctorProfileId();
				Long actualClinicId = doctorProfileService.get(doctorProfileId).getClinic()
				        .getClinic_id();
				if (!actualClinicId.equals(currentClinicId)) {
					logger.info(
					        "Attempted deleting of appointmentId {} by the wrong clinic with id {}, cancelling",
					        appointmentId, currentClinicId);
				} else {
					State state = stateService.getByType(StateType.DELETED.getName());
					appointmentToDelete.setState(state);
					dao.save(appointmentToDelete);
					logger.info("Marking as deleted Appointment with id {} successful",
					        appointmentId);
				}
			}
		} else {
			logger.warn("Appointment Id is null, nothing to mark deleted");
		}
	}

}
