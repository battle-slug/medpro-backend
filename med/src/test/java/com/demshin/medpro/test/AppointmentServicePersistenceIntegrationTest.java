package com.demshin.medpro.test;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.context.web.WebAppConfiguration;

import com.demshin.medpro.configuration.MySQLconfiguration;
import com.demshin.medpro.entities.Appointment;
import com.demshin.medpro.entities.Clinic;
import com.demshin.medpro.entities.Doctor;
import com.demshin.medpro.service.AppointmentService;
import com.demshin.medpro.service.ClinicService;
import com.demshin.medpro.service.DoctorService;

@RunWith(SpringJUnit4ClassRunner.class)
@WebAppConfiguration
@ContextConfiguration(classes = MySQLconfiguration.class)
public class AppointmentServicePersistenceIntegrationTest {

	@Autowired
	private AppointmentService service;

	@Autowired
	private ClinicService clinicService;

	@Autowired
	private DoctorService doctorService;

	@Test
	public final void create() {
		Appointment appointment = new Appointment();
		SimpleDateFormat sdf = new SimpleDateFormat("dd-M-yyyy hh:mm:ss");
		String dateInStringStart = "19-01-2016 9:30:00";
		String dateInStringStop = "19-01-2016 10:00:00";
		Date start = null;
		Date stop = null;
		try {
			start = sdf.parse(dateInStringStart);
			stop = sdf.parse(dateInStringStop);

		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Doctor doctor = doctorService.get(1L);
		Clinic clinic = clinicService.get(1L);
		appointment.setClinic(clinic);
		appointment.setDoctor(doctor);
		appointment.setStartTime(start);
		appointment.setEndTime(stop);
		service.create(appointment);
	}

}
