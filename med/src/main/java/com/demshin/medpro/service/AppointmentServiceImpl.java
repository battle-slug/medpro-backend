package com.demshin.medpro.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.transaction.Transactional;

import org.joda.time.DateTime;
import org.joda.time.LocalTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demshin.medpro.dao.AppointmentDao;
import com.demshin.medpro.dto.RestResponse;
import com.demshin.medpro.entities.Appointment;
import com.demshin.medpro.entities.Clinic;
import com.demshin.medpro.entities.Day;
import com.demshin.medpro.entities.Doctor;
import com.demshin.medpro.entities.Span;

@Service
@Transactional
public class AppointmentServiceImpl implements AppointmentService {

	@Autowired
	AppointmentDao dao;
	@Autowired
	DoctorService doctorService;
	@Autowired
	ClinicService clinicService;
	@Autowired
	ScheduleService scheduleService;

	@Override
	public List<Appointment> getAllByDoctorAndClinic(String doctor_id, String clinic_id) {
		if (clinic_id.matches("[0-9]+") && doctor_id.matches("[0-9]+")) {
			Long clinic = Long.parseLong(clinic_id);
			Long doctor = Long.parseLong(doctor_id);
			return dao.getAllByDoctorAndClinic(doctor, clinic);
		}
		return new ArrayList<Appointment>();
	}

	@Override
	public RestResponse create(Appointment appointment) {
		StringBuilder error = new StringBuilder();
		Long doctor_id = appointment.getDoctor_id();
		Long clinic_id = appointment.getClinic_id();
		Doctor doctor = doctorService.get(doctor_id);
		if (doctor == null)
			error.append("Doctor not found with id: ").append(doctor_id);
		Clinic clinic = clinicService.get(clinic_id);
		if (clinic == null)
			error.append(" Clinic not found with id: ").append(clinic_id);
		if (!isDateTimeFree(doctor_id, clinic_id, appointment.getStartTime(), appointment.getEndTime()))
			error.append(" Time is busy");
		RestResponse restResponse = new RestResponse();
		String errorString = error.toString();
		
			appointment.setClinic(clinic);
			appointment.setDoctor(doctor);
			System.out.println("Appointment service invoked, proceeding to dao");
			dao.create(appointment);
		
		restResponse.setMessage("OK");

		return restResponse;
	}

	private boolean isDateTimeFree(Long doctor_id, Long clinic_id, Date startDate, Date endDate) {
		DateTime dt = new DateTime(startDate);
		DateTime dtend = new DateTime(endDate);
		LocalTime appTime = dt.toLocalTime();
		LocalTime appEndTime = dtend.toLocalTime();
		List<Day> schedule = scheduleService.getMonthSchedule(doctor_id.toString(), clinic_id.toString(),
				dt.getMonthOfYear(), dt.getYear());
		List<Span> spans = schedule.get(dt.getDayOfMonth() - 1).getSpans();
		Iterator<Span> spansI = spans.iterator();
		while (spansI.hasNext()) {
			Span span = spansI.next();
			LocalTime startTime = new LocalTime(span.getStart());
			if (startTime.equals(appTime)) {
				LocalTime endTime = new LocalTime(span.getEnd());
				if (endTime.equals(appEndTime))
					return true;
			}
		}
		return false;
	}

	@Override
	public List<Appointment> getByDoctorClinicMonth(String doctor_id, String clinic_id, int monthNumber, int year) {
		if (clinic_id.matches("[0-9]+") && doctor_id.matches("[0-9]+")) {
			Long clinic = Long.parseLong(clinic_id);
			Long doctor = Long.parseLong(doctor_id);
			return dao.getByDoctorClinicMonthYear(doctor, clinic, monthNumber, year);
		}
		return new ArrayList<Appointment>();
	}

}
