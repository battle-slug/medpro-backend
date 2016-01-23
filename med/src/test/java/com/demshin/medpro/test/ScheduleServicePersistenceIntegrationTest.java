package com.demshin.medpro.test;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.context.web.WebAppConfiguration;

import com.demshin.medpro.configuration.MySQLconfiguration;
import com.demshin.medpro.entities.Clinic;
import com.demshin.medpro.entities.Day;
import com.demshin.medpro.entities.Doctor;
import com.demshin.medpro.entities.Schedule;
import com.demshin.medpro.entities.Span;
import com.demshin.medpro.service.ClinicService;
import com.demshin.medpro.service.DoctorService;
import com.demshin.medpro.service.ScheduleService;

@RunWith(SpringJUnit4ClassRunner.class)
@WebAppConfiguration
@ContextConfiguration(classes = MySQLconfiguration.class)
public class ScheduleServicePersistenceIntegrationTest {

	@Autowired
	private ScheduleService service;

	@Autowired
	private ClinicService clinicService;

	@Autowired
	private DoctorService doctorService;

	@Test
	public final void create() {
		Schedule schedule = new Schedule();
		SimpleDateFormat sdf = new SimpleDateFormat("dd-M-yyyy hh:mm:ss");
		String startingString = "01-01-2016 00:00:00";
		String validityString = "30-01-2016 00:00:00";
		Date starting = null;
		Date validity = null;
		Date stop = null;
		try {
			starting = sdf.parse(startingString);
			validity = sdf.parse(validityString);

		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Span span1 = new Span();
		span1.setText("09:30-10:00");
		span1.setStart("09:30");
		span1.setEnd("10:00");
		Span span2 = new Span();
		span2.setText("10:00-10:30");
		span2.setStart("10:00");
		span2.setEnd("10:30");
		List<Span> spans = new ArrayList<Span>();
		spans.add(span1);
		spans.add(span2);
		Day day1 = new Day();
		day1.setDayNumber(1);
		day1.setSpans(spans);

		Span span11 = new Span();
		span11.setText("09:30-10:00");
		span11.setStart("09:30");
		span11.setEnd("10:00");
		Span span22 = new Span();
		span22.setText("10:00-10:30");
		span22.setStart("10:00");
		span22.setEnd("10:30");
		List<Span> spans1 = new ArrayList<Span>();
		spans1.add(span11);
		spans1.add(span22);
		Day day8 = new Day();
		day8.setDayNumber(8);
		day8.setSpans(spans1);
		List<Day> days = new ArrayList<Day>();
		days.add(day1);
		days.add(day8);
		Doctor doctor = doctorService.get(1L);
		Clinic clinic = clinicService.get(67L);
		schedule.setDays(days);
		schedule.setStartingFrom(starting);
		schedule.setValidity(validity);
		schedule.setClinic(clinic);
		schedule.setDoctor(doctor);
		service.create(schedule);
	}

}
