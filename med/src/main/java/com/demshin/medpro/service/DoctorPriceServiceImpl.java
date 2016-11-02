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
import com.demshin.medpro.dto.DoctorShort;
import com.demshin.medpro.dto.Results;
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

	@Autowired
	SpecialityService specialityService;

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
		} else if (!speciality_id.matches("[0-9]+") && clinic_id.matches("[0-9]+") && doctor_id.matches("[0-9]+")) {
			clinicParsed = Long.parseLong(clinic_id);
			doctorParsed = Long.parseLong(doctor_id);
			clinic = clinicService.get(Long.parseLong(clinic_id));
			doctor = doctorService.get(Long.parseLong(doctor_id));
			specialityParsed = specialityService.getByDoctorId(doctorParsed).iterator().next();
		}
		
		else {
			return new ArrayList<DoctorSchedule>();
		}
		Long region_id = clinic.getRegions().getRegion_id();
		Results doctorsResults = doctorService.getDoctorsByFilter(speciality_id, region_id.toString(),
				Boolean.toString(doctor.isKids()), Boolean.toString(doctor.isHome()), 5, 1, "rating");
		List<Doctor> doctors = (List<Doctor>) doctorsResults.getResultList();
		List<DoctorSchedule> schedules = new LinkedList<DoctorSchedule>();
		int i = 0;
		int month = appointmentDate.getMonthOfYear();
		int year = appointmentDate.getYear();
		int day = appointmentDate.getDayOfMonth();

		LocalTime time = appointmentDate.toLocalTime();
		LocalTime upper = time.plusMinutes(Constants.SIMILARS_SCHEDULES_PERIOD);
		LocalTime lower = time.minusMinutes(Constants.SIMILARS_SCHEDULES_PERIOD);
		while (schedules.size() < Constants.SIMILARS_SCHEDULES_NUMBER && i < doctors.size()) {
			Doctor doctorFromSchedules = doctors.get(i);
			if (doctorFromSchedules.getDoctor_id().equals(Long.parseLong(doctor_id))) {
				i++;
				continue;
			}
//			TODO What is this and what does it do?
			for (ClinicPrice clinicPrice : doctorFromSchedules.getClinics()) {
				List<Day> monthSchedule = scheduleService.getMonthSchedule(
				        doctorFromSchedules.getDoctorprofile_id().toString(), month - 1, year,
				        null);
				List<Span> spans = monthSchedule.get(day - 1).getSpans();
				for (Span span : spans) {
					LocalTime startTime = new LocalTime(span.getStart());
					if (startTime.isAfter(lower) && startTime.isBefore(upper)) {
						LocalTime endTime = new LocalTime(span.getEnd());
						DateTime startDate = new DateTime(year, month, day,
						        startTime.getHourOfDay(), startTime.getMinuteOfHour());
						DateTime endDate = new DateTime(year, month, day, endTime.getHourOfDay(),
						        endTime.getMinuteOfHour());
						DoctorShort doctorShort = new DoctorShort(doctorFromSchedules.getDoctor_id(), doctorFromSchedules.getFirstName(),
						        doctorFromSchedules.getLastName(), doctorFromSchedules.getImage());

						long specialityId = specialityService
						        .getByDoctorId(doctorFromSchedules.getDoctor_id()).get(0);
						String specialityName = specialityService.get(specialityId).getSpecName();
						schedules
						        .add(new DoctorSchedule(doctorShort, clinicPrice, startDate.toDate(), endDate.toDate(),
						                specialityName));
						break;
					}

				}
			}
			i++;
		}

		return schedules;
	}

}
