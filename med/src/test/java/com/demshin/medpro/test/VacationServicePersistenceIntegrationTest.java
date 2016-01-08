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
import com.demshin.medpro.entities.Clinic;
import com.demshin.medpro.entities.Doctor;
import com.demshin.medpro.entities.Vacation;
import com.demshin.medpro.service.ClinicService;
import com.demshin.medpro.service.DoctorService;
import com.demshin.medpro.service.VacationService;

@RunWith(SpringJUnit4ClassRunner.class)
@WebAppConfiguration
@ContextConfiguration(classes = MySQLconfiguration.class)
public class VacationServicePersistenceIntegrationTest {

	@Autowired
	private VacationService service;

	@Autowired
	private ClinicService clinicService;

	@Autowired
	private DoctorService doctorService;

	@Test
	public final void create() {
		Vacation vacation = new Vacation();
		SimpleDateFormat sdf = new SimpleDateFormat("dd-M-yyyy hh:mm:ss");
		String dateInStringStart = "20-01-2016 00:00:00";
		String dateInStringStop = "25-01-2016 00:00:00";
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
		vacation.setClinic(clinic);
		vacation.setDoctor(doctor);
		vacation.setStartingdate(start);
		vacation.setEndingdate(stop);
		service.create(vacation);
	}

}
