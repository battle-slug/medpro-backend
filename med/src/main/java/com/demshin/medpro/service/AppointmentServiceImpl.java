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
import com.demshin.medpro.entities.DoctorProfile;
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
	@Autowired
	DoctorProfileService doctorProfileService;

	@Override
	public List<Appointment> getAllByDoctorProfileId(String doctorProfileId) {
		if (doctorProfileId.matches("[0-9]+")) {
			Long doctor = Long.parseLong(doctorProfileId);
			return dao.getAllByDoctorProfileId(doctor);
		}
		return new ArrayList<Appointment>();
	}

	@Override
	public RestResponse create(Appointment appointment) {
		StringBuilder error = new StringBuilder();
		Long doctorProfile_id = appointment.getDoctorprofile_id();

		DoctorProfile doctorProfile = doctorProfileService.get(doctorProfile_id);
		if (doctorProfile == null)
			error.append("Doctor Profile not found with id: ").append(doctorProfile);
		
		if (!isDateTimeFree(doctorProfile_id, appointment.getStartTime(), appointment.getEndTime()))
			error.append(" Time is busy");
		RestResponse restResponse = new RestResponse();
		String errorString = error.toString();


		appointment.setDoctorProfile(doctorProfile);
		System.out.println("Appointment service invoked, proceeding to dao");
		dao.create(appointment);

		restResponse.setMessage("OK");

		return restResponse;
	}

	private boolean isDateTimeFree(Long doctorProfile_id, Date startDate, Date endDate) {
		DateTime dt = new DateTime(startDate);
		DateTime dtend = new DateTime(endDate);
		LocalTime appTime = dt.toLocalTime();
		LocalTime appEndTime = dtend.toLocalTime();
		List<Day> schedule = scheduleService.getMonthSchedule(doctorProfile_id.toString(),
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
	public List<Appointment> getByDoctorProfileMonth(String doctorProfileId,int monthNumber, int year) {
		if (doctorProfileId.matches("[0-9]+")) {
			Long doctor = Long.parseLong(doctorProfileId);
			return dao.getByDoctorProfileIdMonthYear(doctor, monthNumber, year);
		}
		return new ArrayList<Appointment>();
	}

}
