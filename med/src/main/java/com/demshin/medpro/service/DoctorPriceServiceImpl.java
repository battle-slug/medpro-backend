package com.demshin.medpro.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;

import javax.transaction.Transactional;

import org.joda.time.DateTime;
import org.joda.time.LocalTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demshin.medpro.dao.DoctorPriceDao;
import com.demshin.medpro.dto.DoctorSchedule;
import com.demshin.medpro.entities.Clinic;
import com.demshin.medpro.entities.ClinicPrice;
import com.demshin.medpro.entities.Day;
import com.demshin.medpro.entities.Doctor;
import com.demshin.medpro.entities.DoctorPrice;
import com.demshin.medpro.entities.Span;
import com.demshin.medpro.util.Constants;

@Service
@Transactional
public class DoctorPriceServiceImpl implements DoctorPriceService {

	@Autowired
	DoctorPriceDao dao;

	@Autowired
	ClinicService clinicService;

	@Autowired
	ScheduleService scheduleService;

	@Autowired
	DoctorService doctorService;

	@Override
	public List<DoctorPrice> getByClinicAndSpeciality(String clinic_id, String speciality_id) {
		if (speciality_id.matches("[0-9]+") && clinic_id.matches("[0-9]+")) {
			return dao.getByClinicAndSpeciality(Long.parseLong(clinic_id), Long.parseLong(speciality_id));
		} else if (clinic_id.matches("[0-9]+")) {
			return dao.getByClinicId(Long.parseLong(clinic_id));
		}
		return new ArrayList<DoctorPrice>();
	}

	@Override
	public List<DoctorSchedule> getByClinicSpecialitySchedule(String clinic_id, String doctor_id, String speciality_id,
			Date date) {
		DateTime appointmentDate = new DateTime(date);
		Clinic clinic = null;
		Doctor doctor = null;
		Long specialityParsed = null;
		Long clinicParsed = null;
		Long doctorParsed = null;
		if (speciality_id.matches("[0-9]+") && clinic_id.matches("[0-9]+") && doctor_id.matches("[0-9]+")) {
			specialityParsed = Long.parseLong(speciality_id);
			clinicParsed = Long.parseLong(clinic_id);
			doctorParsed = Long.parseLong(doctor_id);
			clinic = clinicService.get(Long.parseLong(clinic_id));
			doctor = doctorService.get(Long.parseLong(doctor_id));
		} else {
			return new ArrayList<DoctorSchedule>();
		}
		Long region_id = clinic.getRegions().getRegion_id();
		List<Doctor> doctors =  (List<Doctor>) doctorService.getDoctorsByFilter(speciality_id, region_id.toString(),
				Boolean.toString(doctor.isKids()), Boolean.toString(doctor.isHome()), 1, 5, "rating").getResultList();
		List<DoctorSchedule> schedules = new LinkedList<DoctorSchedule>();
		int i = 0;
		int month = appointmentDate.getMonthOfYear();
		int year = appointmentDate.getYear();
		int day = appointmentDate.getDayOfMonth();

		LocalTime time = appointmentDate.toLocalTime();
		LocalTime upper = time.plusMinutes(Constants.SIMILARS_SCHEDULES_PERIOD);
		LocalTime lower = time.minusMinutes(Constants.SIMILARS_SCHEDULES_PERIOD);
		while (schedules.size() < Constants.SIMILARS_SCHEDULES_NUMBER && i < doctors.size()) {
			Doctor d = doctors.get(i);
			for (ClinicPrice c : doctor.getClinics()) {
				List<Day> monthSchedule = scheduleService.getMonthSchedule(d.getDoctor_id().toString(),
						c.getId().getClinic_id().toString(), month, year);
				List<Span> spans = monthSchedule.get(day - 1).getSpans();
				for (Span span : spans) {
					LocalTime startTime = new LocalTime(span.getStart());
					if (startTime.isAfter(lower) && startTime.isBefore(upper)) {
						DateTime newDate = new DateTime(year, month, day, startTime.getHourOfDay(),
								startTime.getMinuteOfHour());
						schedules.add(new DoctorSchedule(d.getDoctor_id(), d.getFirstName(), d.getLastName(),
								d.getPrice(), c, newDate.toDate()));
						break;
					}

				}
			}
			i++;
		}

		return schedules;
	}

}
