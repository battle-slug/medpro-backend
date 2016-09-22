package com.demshin.medpro.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

import javax.transaction.Transactional;

import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import org.joda.time.LocalTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demshin.medpro.dao.ScheduleDao;
import com.demshin.medpro.dto.ScheduleVacationsDTO;
import com.demshin.medpro.entities.Appointment;
import com.demshin.medpro.entities.Day;
import com.demshin.medpro.entities.DoctorProfile;
import com.demshin.medpro.entities.Interval;
import com.demshin.medpro.entities.Schedule;
import com.demshin.medpro.entities.Span;
import com.demshin.medpro.entities.Vacation;

@Service
@Transactional
public class ScheduleServiceImpl implements ScheduleService {
	private static final Logger logger = LoggerFactory.getLogger(ScheduleServiceImpl.class);
	@Autowired
	ScheduleDao dao;

	@Autowired
	VacationService vacationService;

	@Autowired
	AppointmentService appointmentService;

	@Autowired
	DoctorProfileService doctorProfileService;

	@Override
	public List<Schedule> getAllByDoctorProfileId(String doctorProfileId) {
		if (doctorProfileId.matches("[0-9]+")) {
			Long doctorProfileIdLong = Long.parseLong(doctorProfileId);
			return dao.getAllByDoctorProfileId(doctorProfileIdLong);
		}
		return new ArrayList<Schedule>();
	}

	@Override
	public Schedule save(Schedule schedule) {
		// TODO Auto-generated method stub
		return dao.save(schedule);
	}

	/**
	 * Returns requested month prospect schedule from provided schedule
	 * template.
	 * 
	 * @param scheduleTemplate
	 * @param monthNumber
	 *            0-11
	 * @param year
	 * @return List of days with computed spans
	 */
	@Override
	public List<Day> getMonthSchedule(ScheduleVacationsDTO dto, int monthNumber, int year) {
		Day[] month = computeMonthSchedule(dto.getSchedule(), monthNumber, year);
		addVacations(month, monthNumber, year, dto.getVacations());
		return Arrays.asList(month);
	}

	/**
	 * Returns month actual schedule based on the template stored in database,
	 * takes into account vacation and existing appointments over all clinics.
	 * 
	 * @param doctor_id
	 * @param clinic_id
	 * @param monthNumber
	 *            1-12
	 * @param year
	 * @return list of days with computed spans
	 * 
	 */
	@Override
	public List<Day> getMonthSchedule(String doctorProfileId, int monthNumber, int year, Long currentAppointmentId) {
		int daysOfMonth = daysOfMonth(year, monthNumber);
		List<Schedule> scheduleTemplates = getAllByDoctorProfileId(doctorProfileId);
		if (scheduleTemplates.isEmpty()) {
			Day[] month = new Day[daysOfMonth];
			for (int i = 0; i < daysOfMonth; i++) {
				month[i] = new Day();
			}
			return Arrays.asList(month);
		}
		Schedule scheduleTemplateActive = scheduleTemplates.get(0);
		Day[] month = computeMonthSchedule(scheduleTemplateActive, monthNumber, year);
		DateTime firstDateOfMonth = new DateTime(year, monthNumber, 1, 0, 0, 0, 000);
		// get first and last days of month

		DateTime lastDateOfMonth = new DateTime(year, monthNumber, daysOfMonth, 0, 0, 0, 000);
		// removing already busy spans
		removeBusy(month, doctorProfileId, monthNumber, year, currentAppointmentId);
		// adding vacations by deleting schedule for vacation days
		List<Vacation> vacations = vacationService.getAllByDoctorProfileId(doctorProfileId, firstDateOfMonth.toDate(),
				lastDateOfMonth.toDate());
		addVacations(month, monthNumber, year, vacations);
		return Arrays.asList(month);
	}
	
	private void addCopiesOfAllSpans(List<Interval> intervals, List<Span> spans) {
		for (Interval interval : intervals) {
			for (Span span : interval.getSpans()) {
				Span newSpan = new Span();
				newSpan.setSpan_id(span.getSpan_id());
				newSpan.setBusy(span.isBusy());
				newSpan.setText(span.getText());
				newSpan.setStart(span.getStart());
				newSpan.setEnd(span.getEnd());
				spans.add(newSpan);
			}
		}
	}

	/**
	 * Helping method computing schedule based on provided template, month
	 * number (1-12) and year. Doesn't take into account vacations and
	 * appointments.
	 * 
	 * @param scheduleTemplate
	 * @param monthNumber
	 * @param year
	 * @return Day[]
	 */
	private Day[] computeMonthSchedule(Schedule scheduleTemplate, int monthNumber, int year) {
		int daysOfMonth = daysOfMonth(year, monthNumber);
		Day[] month = new Day[daysOfMonth];
		for (int i = 0; i < daysOfMonth; i++) {
			month[i] = new Day();
		}
		List<Day> days = scheduleTemplate.getDays();
		DateTime firstDateOfMonth = new DateTime(year, monthNumber, 1, 0, 0, 0, 000).withZone(DateTimeZone.UTC);
		// get first and last days of month
		int week = firstDateOfMonth.getWeekOfWeekyear();
		int dayOfWeek = firstDateOfMonth.getDayOfWeek();

		// identify what day of week the first day of month is
		if (week % 2 != 0)

		{
			// differentiate odd week from even week
			for (Day dayOfSchedule : days) {
				int dayOfWeekSchedule = dayOfSchedule.getDayNumber();
				if (dayOfWeekSchedule > 7)
					continue;
				// then it's day of even week and should not be applied
				else {
					int day = 0;
					if (dayOfWeekSchedule >= dayOfWeek) {
						// means that first occurence of this Day will be on the
						// first week of the month
						day = dayOfWeekSchedule - dayOfWeek;
						// day of the month the dayOfSchedule should be
						// applied to for a first time
						month[day].setDayNumber(dayOfSchedule.getDayNumber());
						ArrayList<Span> newSpans = new ArrayList<Span>();
						List<Interval> intervals = dayOfSchedule.getIntervals();
						addCopiesOfAllSpans(intervals, newSpans);
//						for (Interval interval : intervals) {
//							newSpans.addAll(interval.getSpans());
//						}

						month[day].setSpans(newSpans);
					} else {
						day = dayOfWeekSchedule - dayOfWeek + 14;
						// else first occurence will be in two weeks (14 days)
						// minus diff after first day of month
						month[day].setDayNumber(dayOfSchedule.getDayNumber());
						ArrayList<Span> newSpans = new ArrayList<Span>();
						List<Interval> intervals = dayOfSchedule.getIntervals();
						addCopiesOfAllSpans(intervals, newSpans);
//						for (Interval interval : intervals) {
//							newSpans.addAll(interval.getSpans());
//						}
						month[day].setSpans(newSpans);
					}
					int i = day + 14;
					while (i < daysOfMonth) {
						month[i].setDayNumber(dayOfSchedule.getDayNumber());
						ArrayList<Span> newSpans = new ArrayList<Span>();
						List<Interval> intervals = dayOfSchedule.getIntervals();
						addCopiesOfAllSpans(intervals, newSpans);
//						for (Interval interval : intervals) {
//							newSpans.addAll(interval.getSpans());
//						}
						month[i].setSpans(newSpans);
						i += 14;
					}
				}
			}
			for (Day dayOfSchedule : days) {
				int dayOfWeekSchedule = dayOfSchedule.getDayNumber();
				if (dayOfWeekSchedule <= 7)
					continue;
				// go to iterate over even week now
				else {
					// find beginning of first even week
					int day = 7 - dayOfWeek;
					// how many days to Monday
					day += dayOfWeekSchedule - 7;
					month[day].setDayNumber(dayOfSchedule.getDayNumber());
					ArrayList<Span> newSpans = new ArrayList<Span>();
					List<Interval> intervals = dayOfSchedule.getIntervals();
					addCopiesOfAllSpans(intervals, newSpans);
//					for (Interval interval : intervals) {
//						newSpans.addAll(interval.getSpans());
//					}
					month[day].setSpans(newSpans);
					int i = day + 14;
					while (i < daysOfMonth) {
						month[i].setDayNumber(dayOfSchedule.getDayNumber());
						ArrayList<Span> newSpans1 = new ArrayList<Span>();
						List<Interval> intervals1 = dayOfSchedule.getIntervals();
						addCopiesOfAllSpans(intervals1, newSpans1);
//						for (Interval interval : intervals1) {
//							newSpans1.addAll(interval.getSpans());
//						}
						month[i].setSpans(newSpans1);
						i += 14;
					}
				}
			}
		} else

		{
			for (Day dayOfSchedule : days) {
				int dayOfWeekSchedule = dayOfSchedule.getDayNumber();
				if (dayOfWeekSchedule <= 7)
					continue;
				else {
					int day = 0;
					if (dayOfWeekSchedule - 7 >= dayOfWeek) {
						day = dayOfWeekSchedule - 7 - dayOfWeek;
						month[day].setDayNumber(dayOfSchedule.getDayNumber());
						ArrayList<Span> newSpans = new ArrayList<Span>();
						List<Interval> intervals = dayOfSchedule.getIntervals();
						addCopiesOfAllSpans(intervals, newSpans);
//						for (Interval interval : intervals) {
//							newSpans.addAll(interval.getSpans());
//						}
						month[day].setSpans(newSpans);
					} else {
						day = dayOfWeekSchedule - 7 - dayOfWeek + 14;
						month[day].setDayNumber(dayOfSchedule.getDayNumber());
						ArrayList<Span> newSpans = new ArrayList<Span>();
						List<Interval> intervals = dayOfSchedule.getIntervals();
						addCopiesOfAllSpans(intervals, newSpans);
//						for (Interval interval : intervals) {
//							newSpans.addAll(interval.getSpans());
//						}
						month[day].setSpans(newSpans);
					}
					int i = day + 14;
					while (i < daysOfMonth) {
						month[i].setDayNumber(dayOfSchedule.getDayNumber());
						ArrayList<Span> newSpans = new ArrayList<Span>();
						List<Interval> intervals = dayOfSchedule.getIntervals();
						addCopiesOfAllSpans(intervals, newSpans);
//						for (Interval interval : intervals) {
//							newSpans.addAll(interval.getSpans());
//						}
						month[i].setSpans(newSpans);
						i += 14;
					}
				}
			}
			for (Day dayOfSchedule : days) {
				int dayOfWeekSchedule = dayOfSchedule.getDayNumber();
				if (dayOfWeekSchedule > 7)
					continue;
				else {
					int day = 7 - dayOfWeek;
					// how many days to Monday
					day += dayOfWeekSchedule;
					month[day].setDayNumber(dayOfSchedule.getDayNumber());
					ArrayList<Span> newSpans = new ArrayList<Span>();
					List<Interval> intervals = dayOfSchedule.getIntervals();
					addCopiesOfAllSpans(intervals, newSpans);
//					for (Interval interval : intervals) {
//						newSpans.addAll(interval.getSpans());
//					}
					month[day].setSpans(newSpans);
					int i = day + 14;
					while (i < daysOfMonth) {
						month[i].setDayNumber(dayOfSchedule.getDayNumber());
						ArrayList<Span> newSpans1 = new ArrayList<Span>();
						List<Interval> intervals1 = dayOfSchedule.getIntervals();
						addCopiesOfAllSpans(intervals1, newSpans1);
//						for (Interval interval : intervals1) {
//							newSpans1.addAll(interval.getSpans());
//						}
						month[i].setSpans(newSpans1);
						i += 14;
					}
				}
			}
		}
		sortSpans(month);
		return month;
	}

	private void sortSpans(Day[] month) {
		for (int i = 0; i < month.length; i++) {
			month[i].getSpans().sort(null);
		}
	}

	private void removeBusy(Day[] month, String doctorProfileId, int monthNumber, int year, Long currentAppointmentId) {
		List<Appointment> appointments = appointmentService.getByDoctorProfileMonth(doctorProfileId, monthNumber, year);
		for (Appointment appointment : appointments) {
			if (appointment.getId().equals(currentAppointmentId)) {
				continue;
			}
			Date appDate = appointment.getStartTime();
			DateTime jappDate = new DateTime(appDate).withZone(DateTimeZone.UTC);
			LocalTime appTime = jappDate.toLocalTime();
			int day = jappDate.getDayOfMonth();
			List<Span> spans = month[day - 1].getSpans();
			Iterator<Span> spansI = spans.iterator();
			while (spansI.hasNext()) {
				Span span = spansI.next();
				LocalTime startTime = new LocalTime(span.getStart());
				if (startTime.equals(appTime)) {
					span.setBusy(true);
					break;
				}
			}
		}
	}

	private void addVacations(Day[] month, int monthNumber, int year, List<Vacation> vacations) {
		DateTime firstDateOfMonth = new DateTime(year, monthNumber, 1, 0, 0, 0, 000);
		// get first and last days of month
		int daysOfMonth = daysOfMonth(year, monthNumber);
		DateTime lastDateOfMonth = new DateTime(year, monthNumber, daysOfMonth, 0, 0, 0, 000);
		for (Vacation vacation : vacations) {
			DateTime start = new DateTime(vacation.getStartingdate());
			DateTime end = new DateTime(vacation.getEndingdate());
			if (!start.isAfter(firstDateOfMonth) && !end.isBefore(lastDateOfMonth)) {
				for (int i = 0; i < month.length; i++) {
					month[i] = new Day();
				}
			} else if (!start.isAfter(firstDateOfMonth)
					&& (!end.isBefore(firstDateOfMonth) && !end.isAfter(lastDateOfMonth))) {
				for (int i = 0; i < end.getDayOfMonth(); i++) {
					month[i] = new Day();
				}
			} else if (start.isAfter(firstDateOfMonth) && !end.isBefore(lastDateOfMonth)) {
				for (int i = start.getDayOfMonth() - 1; i < month.length; i++) {
					month[i] = new Day();
				}
			} else if (start.isAfter(firstDateOfMonth) && end.isBefore(lastDateOfMonth)) {
				for (int i = start.getDayOfMonth() - 1; i < end.getDayOfMonth(); i++) {
					month[i] = new Day();
				}
			}
		}
	}

	private static int daysOfMonth(int year, int month) {

		DateTime dateTime = new DateTime(year, month, 14, 12, 0, 0, 000);
		return dateTime.dayOfMonth().getMaximumValue();
	}

	@Override
	public List<Day> getAllDoctorIntervals(String doctor_id) {
		logger.info("Preparing list of days from schedule of doctor with id {}", doctor_id);
		if (doctor_id == null || doctor_id == "")
			return new ArrayList<Day>();
		Long doctorIdParsed = Long.parseLong(doctor_id);
		List<Schedule> schedules = dao.getAllDoctorSchedules(doctorIdParsed);
		if (schedules.size() == 0)
			return new ArrayList<Day>();
		List<Day> days = new LinkedList<Day>();
		for (Schedule schedule : schedules) {
			days.addAll(schedule.getDays());
		}
		return days;
	}

	@Override
	public List<Day> getMonthScheduleClinicIdDoctorId(Long clinicId, Long doctorId,
	        Integer monthNumber, Integer yearNumber) {
		logger.info("Getting month schedule for clinicId {}, doctorId {}, month {}, year {}",
		        clinicId, doctorId, monthNumber, yearNumber);
		DoctorProfile doctorProfile = doctorProfileService.getByClinicIdDoctorId(clinicId,
		        doctorId);
		Long doctorProfileId = -1L;
		if (doctorProfile != null) {
			doctorProfileId = doctorProfile.getDoctorprofile_id();
		}

		return getMonthSchedule(doctorProfileId.toString(), monthNumber, yearNumber, null);
	}

}
