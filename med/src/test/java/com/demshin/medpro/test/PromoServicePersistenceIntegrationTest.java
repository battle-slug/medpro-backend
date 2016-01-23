package com.demshin.medpro.test;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.context.web.WebAppConfiguration;

import com.demshin.medpro.configuration.MySQLconfiguration;
import com.demshin.medpro.entities.Clinic;
import com.demshin.medpro.entities.Promo;
import com.demshin.medpro.entities.Speciality;
import com.demshin.medpro.service.ClinicService;
import com.demshin.medpro.service.PromoService;
import com.demshin.medpro.service.SpecialityService;

@RunWith(SpringJUnit4ClassRunner.class)
@WebAppConfiguration
@ContextConfiguration(classes = MySQLconfiguration.class)
public class PromoServicePersistenceIntegrationTest {

	@Autowired
	private PromoService service;

	@Autowired
	private ClinicService clinicService;

	@Autowired
	private SpecialityService specService;

	@Test
	public final void create() {
		Promo promo = new Promo();
		SimpleDateFormat sdf = new SimpleDateFormat("dd-M-yyyy hh:mm:ss");
		String dateInStringStart = "29-01-2016 9:30:00";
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
		List<Speciality> specs = specService.getAll();
		Set<Speciality> toAdd = new HashSet<Speciality>();
		toAdd.add(specs.get(1));
		toAdd.add(specs.get(2));
		Clinic clinic = clinicService.get(1L);
		promo.setClinic(clinic);
		promo.setText("kjadhfkjadhfkjladhflkjadhfkljadhfljkadhfkljhadjkflhadlkhflkdhflk");
		promo.setName("22222222");
		promo.setValidFrom(start);
		promo.setValidTo(stop);
		promo.setSpecialities(toAdd);
		service.create(promo);
	}

}
