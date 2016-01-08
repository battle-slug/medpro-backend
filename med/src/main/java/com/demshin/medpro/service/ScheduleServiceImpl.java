package com.demshin.medpro.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;

import javax.transaction.Transactional;

import org.joda.time.DateTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demshin.medpro.dao.ScheduleDao;
import com.demshin.medpro.entities.Appointment;
import com.demshin.medpro.entities.Day;
import com.demshin.medpro.entities.Schedule;
import com.demshin.medpro.entities.Vacation;

@Service
@Transactional
public class ScheduleServiceImpl implements ScheduleService {
	@Autowired
	ScheduleDao dao;

	@Autowired
	VacationService vacationService;

	@Autowired
	AppointmentService appointmentService;

	@Override
	public List<Schedule> getAllByDoctorAndClinic(String doctor_id, String clinic_id) {
		if (clinic_id.matches("[0-9]+") && doctor_id.matches("[0-9]+")) {
			Long clinic = Long.parseLong(clinic_id);
			Long doctor = Long.parseLong(doctor_id);
			return dao.getAllByDoctorAndClinic(doctor, clinic);
		}
		return new ArrayList<Schedule>();
	}

	@Override
	public Schedule create(Schedule schedule) {
		// TODO Auto-generated method stub
		return dao.create(schedule);
	}

	@Override
	public List<Day> getMonthSchedule(String doctor_id, String clinic_id, int monthNumber) {
		List<Schedule> schedules = getAllByDoctorAndClinic(doctor_id, clinic_id);
		Schedule scheduleActive = schedules.get(0);
		List<Vacation> vacations = vacationService.getAllByDoctorAndClinic(doctor_id, clinic_id);
		int year = Calendar.getInstance().get(Calendar.YEAR);
		int currentMonth = Calendar.getInstance().get(Calendar.MONTH);
		if (currentMonth > monthNumber) {
			year++;
		}
		int daysOfMonth = daysOfMonth(year, monthNumber);
		Day[] month = new Day[daysOfMonth];
		for (int i = 0; i < daysOfMonth; i++) {
			month[i] = new Day();
		}
		List<Day> days = scheduleActive.getDays();
		DateTime dateTime = new DateTime(year, monthNumber, 1, 0, 0, 0, 000);
		// get first day of month
		int week = dateTime.getWeekOfWeekyear();
		int dayOfWeek = dateTime.getDayOfWeek();
		// identify what day of week the first day of month is
		if (week % 2 != 0) {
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
						month[day] = dayOfSchedule;
					} else {
						day = dayOfWeekSchedule - dayOfWeek + 14;
						// else first occurence will be in two weeks (14 days)
						// minus diff after first day of month
						month[day] = dayOfSchedule;
					}
					int i = day + 14;
					while (i < daysOfMonth) {
						month[i] = dayOfSchedule;
						i += 14;
					}
				}
			}
			for (Day dayOfSchedule : days) {
				int dayOfWeekSchedule = dayOfSchedule.getDayNumber();
				if (dayOfWeekSchedule < 7)
					continue;
				// go to iterate over even week now
				else {
					// find beginning of first even week
					int day = 8 - dayOfWeek;
					// how many days to Monday
					month[day] = dayOfSchedule;
					int i = day + 14;
					while (i < daysOfMonth) {
						month[i] = dayOfSchedule;
						i += 14;
					}
				}
			}
		} else {
			for (Day dayOfSchedule : days) {
				int dayOfWeekSchedule = dayOfSchedule.getDayNumber();
				if (dayOfWeekSchedule < 7)
					continue;
				else {
					int day = 0;
					if (dayOfWeekSchedule >= dayOfWeek) {
						day = dayOfWeekSchedule - dayOfWeek;
						month[day] = dayOfSchedule;
					} else {
						day = dayOfWeekSchedule - dayOfWeek + 14;
						month[day] = dayOfSchedule;
					}
					int i = day + 14;
					while (i < daysOfMonth) {
						month[i] = dayOfSchedule;
						i += 14;
					}
				}
			}
			for (Day dayOfSchedule : days) {
				int dayOfWeekSchedule = dayOfSchedule.getDayNumber();
				if (dayOfWeekSchedule > 7)
					continue;
				else {
					int day = 8 - dayOfWeek;
					month[day] = dayOfSchedule;
					int i = day + 14;
					while (i < daysOfMonth) {
						month[i] = dayOfSchedule;
						i += 14;
					}
				}
			}
		}
		List<Appointment> appointments = appointmentService.getByDoctorClinicMonth(doctor_id, clinic_id, monthNumber);
		for (Appointment appointment : appointments) {
			
		}
		return Arrays.asList(month);
	}

	private static int daysOfMonth(int year, int month) {

		DateTime dateTime = new DateTime(year, month, 14, 12, 0, 0, 000);
		return dateTime.dayOfMonth().getMaximumValue();
	}

}
