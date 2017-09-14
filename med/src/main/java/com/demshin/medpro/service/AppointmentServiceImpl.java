package com.demshin.medpro.service;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.mail.MessagingException;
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
import com.demshin.medpro.entities.Counters;
import com.demshin.medpro.entities.Day;
import com.demshin.medpro.entities.DoctorProfile;
import com.demshin.medpro.entities.InsuranceCompany;
import com.demshin.medpro.entities.Patient;
import com.demshin.medpro.entities.Span;
import com.demshin.medpro.entities.State;
import com.demshin.medpro.exception.IllegalDataException;
import com.demshin.medpro.mail.EmailService;
import com.demshin.medpro.util.Constants;
import com.demshin.medpro.util.ErrorMessages;
import com.demshin.medpro.util.StateType;
import com.demshin.medpro.util.Utils;
import com.demshin.medpro.validation.ValidationService;
import com.google.common.base.Strings;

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
	@Autowired
	EmailService emailService;
	@Autowired
	NoHtmlSanitizer noHtmlSanitizer;

	@Autowired
	CountersService countersService;

	private SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");

	private List<String> sanitizeAllFields(Appointment appointment) {
		List<String> errors = new ArrayList<>();
		int errorsCounter = 0;
		String comments = Strings.nullToEmpty(appointment.getComments());
		if (!noHtmlSanitizer.sanitize(comments).equals(comments)) {
			errorsCounter++;
		}
		Patient patient = appointment.getPatient();

		String name = Strings.nullToEmpty(patient.getName());
		if (!noHtmlSanitizer.sanitize(name).equals(name)) {
			errorsCounter++;
		}
		String address = Strings.nullToEmpty(patient.getAddress());
		if (!noHtmlSanitizer.sanitize(address).equals(address)) {
			errorsCounter++;
		}
		// Replace '+' since the sanitizer escapes it and equality check fails.
		String phone = Strings.nullToEmpty(patient.getPhone()).replace("+", "");
		if (!noHtmlSanitizer.sanitize(phone).equals(phone)) {
			errorsCounter++;
		}
		// Replace '@' since the sanitizer escapes it and equality check fails.
		String email = Strings.nullToEmpty(patient.getEmail()).replace("@", "");
		if (!noHtmlSanitizer.sanitize(email).equals(email)) {
			errorsCounter++;
		}
		String nif = Strings.nullToEmpty(patient.getNif());
		if (!noHtmlSanitizer.sanitize(nif).equals(nif)) {
			errorsCounter++;
		}
		String insuranceNumber = Strings.nullToEmpty(patient.getInsuranceNumber());
		if (!noHtmlSanitizer.sanitize(insuranceNumber).equals(insuranceNumber)) {
			errorsCounter++;
		}
		String cardNumber = Strings.nullToEmpty(patient.getCardNumber());
		if (!noHtmlSanitizer.sanitize(cardNumber).equals(cardNumber)) {
			errorsCounter++;
		}

		if (errorsCounter > 0) {
			errors.add(ErrorMessages.HTML_SANITIZING_ERROR);
		}
		return errors;
	}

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
		errors.addAll(validationService.validateNotEmptyField(
		        appointment.getPatient().getInsuranceNumber(), "Insurance number"));
		errors.addAll(validationService.validateEmail(appointment.getPatient().getEmail()));
		errors.addAll(validationService.validatePhone(appointment.getPatient().getPhone()));
		logger.info("Returning errors list size {} after validating Appointment}", errors.size());
		return errors;
	}

	private List<String> validateAdditionalAppointmentFields(Appointment appointment) {
		logger.info("Validating additional Appointment fields.");
		List<String> errors = new ArrayList<>();

		errors.addAll(validationService
		        .validateNotEmptyField(appointment.getPatient().getBirthDate(), "Birth Date"));
		errors.addAll(validationService.validateNotEmptyField(appointment.getPatient().getAddress(),
		        "Address"));
		logger.info("Returning errors list size {} after validating additional Appointment fields.",
		        errors.size());
		return errors;
	}

	private void sendConfirmationEmail(Appointment appointment, boolean setConfirmationSentFlag) {
		String dateString = Utils.formatDatePT(appointment.getStartTime(), "d 'de' MMMM YYYY");

		String timeString = Utils.formatDatePT(appointment.getStartTime(), "HH:mm");

		DoctorProfile doctorProfile = appointment.getDoctorProfile();

		try {
			emailService.sendAppointmentConfirmation(appointment.getPatient().getName(), appointment.getPatient().getEmail(), dateString, timeString, doctorProfile, doctorProfile.getClinic());
			logger.info(
					"Sent confirmation for appointment with id {}", appointment.getId());
			if (setConfirmationSentFlag) {
				appointment.setPrimaryConfirmationSent(true);
				dao.save(appointment);
			}
		} catch (MessagingException | IOException e) {
			e.printStackTrace();
			logger.error(
					"Failed sending message with appointment confirmation {}", appointment.getId());
		}
	}

	private List<String> validateAndGetAllErrorMessages(Appointment appointment, Long requestedByClinicId) {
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

		// If requestedByClinicId is null that means it's a new appointment, anyone can create it.
		if (requestedByClinicId != null && !requestedByClinicId.equals(doctorProfile.getClinic().getClinic_id())) {
			errors.add(
					"User not authorized.");
		}

		InsuranceCompany insuranceCompany = null;
		if (appointment.getInsuranceCompanyId() != null) {
			insuranceCompany = insuranceCompanyService.get(appointment.getInsuranceCompanyId());
		}

		if (insuranceCompany != null) {
			appointment.setInsuranceCompany(insuranceCompany);
		}
		if (doctorProfileId != null && !isDateTimeInScheduleAndFree(doctorProfileId,
				appointment.getStartTime(),
				appointment.getEndTime(), appointment.getId())) {
			errors.add("Chosen time is busy");
		}
		errors.addAll(validateAppointmentFields(appointment));
		errors.addAll(sanitizeAllFields(appointment));
		return errors;
	}

	@Override
	public Appointment edit(Appointment appointment, Long requestedByClinicId) throws IllegalDataException {
		List<String> errors = validateAndGetAllErrorMessages(appointment, requestedByClinicId);

		if (!errors.isEmpty()) {
			logger.info("Found {} errors while validating appointmet {}", errors.size(), errors);
			IllegalDataException e = new IllegalDataException();
			e.setCauses(errors);
			throw e;
		}

		State state = stateService.getByType(StateType.CREATED.getName());
		appointment.setState(state);
		if (appointment.getFirstConsultation() == null) {
			appointment.setFirstConsultation(true);
		}

		Appointment oldAppointment = dao.get(appointment.getId());

		if (!oldAppointment.getDoctorProfile().getDoctorprofile_id()
				.equals(appointment.getDoctorProfile().getDoctorprofile_id())
				|| !oldAppointment.getStartTime().equals(appointment.getStartTime())) {
			sendConfirmationEmail(appointment, false);
		}

		appointment = dao.save(appointment);
		logger.info("Saved appointment, id: {}", appointment.getId());

		return appointment;
	}

	@Override
	public Appointment create(Appointment appointment) throws IllegalDataException {
		List<String> errors = validateAndGetAllErrorMessages(appointment, null);
		if (!errors.isEmpty()) {
			logger.info("Found {} errors while validating appointmet {}", errors.size(), errors);
			IllegalDataException e = new IllegalDataException();
			e.setCauses(errors);
			throw e;
		}
		State state = stateService.getByType(StateType.CREATED.getName());
		appointment.setState(state);
		if (appointment.getFirstConsultation() == null) {
			appointment.setFirstConsultation(true);
		}

		appointment = dao.save(appointment);
		logger.info("Saved new appointment, new id: {}", appointment.getId());

		sendConfirmationEmail(appointment, true);

		Counters counters = countersService.get();
		counters.incrementAppointmentsNumber();
		countersService.save(counters);

		return appointment;
	}

	@Override
	public Map<String, Object> getByFilter(Long clinicId, Long doctorProfileId, String name,
	        Long specialityId, String phone, String state, String orderBy, int pageNumber,
	        String beginning, String end) {
		Map params = new HashMap<String, Object>();

		if (clinicId > -1) {
			params.put(Constants.PARAM_CLINIC_ID, clinicId);
		}

		if (doctorProfileId > -1) {
			params.put(Constants.PARAM_DOCTOR_PROFILE_ID, doctorProfileId);
		}

		if (!Strings.isNullOrEmpty(name)) {
			params.put("patientname", name);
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

		if (!beginning.equals(Constants.ALL)) {
			params.put(Constants.PARAM_BEGINNING, beginning);
		}

		if (!end.equals(Constants.ALL)) {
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
	public Appointment get(Long id, Long requestedByClinicId, Boolean isAdmin) throws IllegalDataException {
		Appointment appointment = get(id);
		if (appointment == null) {
			return appointment;
		}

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
				logger.info(
						"Neither doctor profile ID {} nor combination doctor ID {} - clinic ID {} are correct.",
						doctorProfileId, doctorId, clinicId);
			}
		} else {
			doctorProfile = doctorProfileService.get(doctorProfileId);
		}

		if (doctorProfile == null) {
			errors.add(String.format("Doctor Profile not found with id: %s", doctorProfileId));
			logger.info(
					"Appointment with appointmentId {} has wrong doctor profile id",
					id, doctorProfileId);
		}

		if (!isAdmin && requestedByClinicId == null) {
			errors.add(
					"User not authorized.");
			logger.info(
					"Attempted getting appointmentId {} by an anonimous, cancelling");
		}
		else if (!isAdmin && !requestedByClinicId.equals(doctorProfile.getClinic().getClinic_id())) {
			errors.add(
					"User not authorized.");
			logger.info(
					"Attempted getting appointmentId {} by the wrong clinic with id {}, cancelling",
					id, requestedByClinicId);
		}

		if (!errors.isEmpty()) {
			logger.info("Found {} errors while getting appointmet {}", errors.size(), errors);
			IllegalDataException e = new IllegalDataException();
			e.setCauses(errors);
			throw e;
		}

		return appointment;
	}

	private void setPast(Appointment appointment) {
		LocalDateTime now = LocalDateTime.now();
		LocalDateTime appointmentTime = LocalDateTime.from(appointment.getStartTime()
				.toInstant().atZone(ZoneId.of("UTC")));
		appointment.setPast(now.isAfter(appointmentTime));
	}

	@Override
	public Appointment get(Long id) {
		Appointment appointment = dao.get(id);
		if (appointment == null) {
			return appointment;
		}

		setPast(appointment);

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

	@Override
	public void markAsVisitedAndSendReviewRequest(Long currentClinicId, Long id)
	        throws IllegalDataException {
		if (id != null) {
			logger.info("Marking as visited Appointment with id {}", id);
			Appointment appointmentToReview = dao.get(id);
			if (appointmentToReview == null) {
				logger.info("Appointment with id {} not found, nothing to mark as deleted", id);
			} else {

				Long doctorProfileId = appointmentToReview.getDoctorProfileId();
				Long actualClinicId = doctorProfileService.get(doctorProfileId).getClinic()
				        .getClinic_id();
				if (!actualClinicId.equals(currentClinicId)) {
					logger.info(
					        "Attempted altering of appointmentId {} by the wrong clinic with id {}, cancelling",
					        id, currentClinicId);
				} else {
					appointmentToReview.setOccuredByClinic(true);
					Calendar calendar = Calendar.getInstance();
					calendar.add(Calendar.DAY_OF_YEAR, Constants.REVIEW_LINK_VALIDITY_DAYS);
					appointmentToReview.setLinkValidity(calendar.getTime());
					appointmentToReview.setToken(Utils.randomString(20));
					appointmentToReview.setReviewRequestSent(true);
					try {
						emailService.sendLinkWithDescription(
						        appointmentToReview.getPatient().getName(),
						        String.format(Constants.LEAVE_REVIEW_BASE_URL,
						                appointmentToReview.getId(),
						                appointmentToReview.getToken()),
						        Constants.LEAVE_REVIEW_MESSAGE_TEXT,
						        Constants.LEAVE_REVIEW_MESSAGE_SUBJECT,
						        appointmentToReview.getPatient().getEmail(),
						        "link-with-description-email");
						dao.save(appointmentToReview);
					} catch (MessagingException | IOException e) {
						e.printStackTrace();
						logger.error(
						        "Failed sending message with review invitation for appointment {}",
						        id);
						throw new IllegalDataException(
						        "Failed sending message with review invitation");
					}
					logger.info("Marking as visited Appointment with id {} successful", id);
				}
			}
		} else {
			logger.warn("Appointment Id is null, nothing to mark visited");
		}
	}

	@Override
	public long getClinicIdForAppointment(Long id) throws IllegalDataException {

		return dao.getClinicIdForAppointment(id);
	}

}
