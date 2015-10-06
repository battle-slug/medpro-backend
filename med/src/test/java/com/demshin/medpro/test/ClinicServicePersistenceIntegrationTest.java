package com.demshin.medpro.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.context.web.WebAppConfiguration;

import com.demshin.medpro.configuration.MySQLconfiguration;
import com.demshin.medpro.entities.Clinic;
import com.demshin.medpro.entities.District;
import com.demshin.medpro.entities.Doctor;
import com.demshin.medpro.entities.Region;
import com.demshin.medpro.entities.Speciality;
import com.demshin.medpro.service.ClinicService;
import com.demshin.medpro.service.DistrictService;
import com.demshin.medpro.service.DoctorService;
import com.demshin.medpro.service.RegionService;
import com.demshin.medpro.service.SpecialityService;

@RunWith(SpringJUnit4ClassRunner.class)
@WebAppConfiguration
@ContextConfiguration(classes = MySQLconfiguration.class)
public class ClinicServicePersistenceIntegrationTest {

	@Autowired
	private ClinicService service;

	@Autowired
	private DoctorService docService;

	@Autowired
	private DistrictService distService;

	@Autowired
	private RegionService regService;

	@Autowired
	private SpecialityService specService;

	@Test
	public final void create() {
		List<District> districts = distService.getAll();
		List<Region> regions = regService.getAll();
		List<Region> tempReg = new ArrayList<Region>();
		tempReg.add(regions.get(0));
		List<Speciality> specs = specService.getAll();
		List<Speciality> tempSpec = new ArrayList<Speciality>();
		tempSpec.add(specs.get(0));
		List<Doctor> doctors = docService.getAll();
		List<Doctor> tempDoc = new ArrayList<Doctor>();
		tempDoc.add(doctors.get(0));
		Clinic clinic = new Clinic();
		List<District> tempDist = new ArrayList<District>();
		tempDist.add(districts.get(0));
		clinic.setDistricts(tempDist);
		clinic.setSpecialities(specs);
		clinic.setDoctors(tempDoc);
		clinic.setAddress(TestConstants.CLIN_ADDRESS);
		clinic.setCommercial_name(TestConstants.CLIN_COM_NAME);
		clinic.setOfficial_name(TestConstants.CLIN_OF_NAME);
		clinic.setPhone(TestConstants.CLIN_PHONE);
		service.create(clinic);
	}

	@Test
	public final void getAll() {
		List<Clinic> clinics = service.getAll();
		assertFalse(clinics.isEmpty());
	}

	@Test
	public final void getById() {
		assertEquals(TestConstants.CLIN_COM_NAME, service.get(TestConstants.ID).getCommercial_name());
	}

	@Test
	public final void delete() {
		assertTrue(service.delete(TestConstants.ID));
	}

}
