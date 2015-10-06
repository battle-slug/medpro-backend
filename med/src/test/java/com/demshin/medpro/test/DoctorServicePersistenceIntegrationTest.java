package com.demshin.medpro.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import java.util.ArrayList;
import java.util.List;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.context.web.WebAppConfiguration;

import com.demshin.medpro.configuration.MySQLconfiguration;
import com.demshin.medpro.entities.District;
import com.demshin.medpro.entities.Doctor;
import com.demshin.medpro.entities.Region;
import com.demshin.medpro.entities.Speciality;
import com.demshin.medpro.service.DistrictService;
import com.demshin.medpro.service.DoctorService;
import com.demshin.medpro.service.RegionService;
import com.demshin.medpro.service.SpecialityService;

@RunWith(SpringJUnit4ClassRunner.class)
@WebAppConfiguration
@ContextConfiguration(classes = MySQLconfiguration.class)
public class DoctorServicePersistenceIntegrationTest {

	@Autowired
	private DoctorService service;

	@Autowired
	DistrictService distService;

	@Autowired
	RegionService regService;

	@Autowired
	SpecialityService specService;

	@Test
	public final void create() {
		List<District> districts = distService.getAll();
		List<Region> regions = regService.getAll();
		List<Speciality> specs = specService.getAll();
		Doctor doctor = new Doctor();
		doctor.setFirstName(TestConstants.DOC_FIRST_NAME);
		doctor.setLastName(TestConstants.DOC_LAST_NAME);
		List<Region> tempRegs = new ArrayList<Region>();
		tempRegs.add(regions.get(0));
		doctor.setDistricts(districts);
		doctor.setRegions(tempRegs);
		doctor.setSpecialities(specs);
		service.create(doctor);
	}

	@Test
	public final void getAll() {
		List<Doctor> doctors = service.getAll();
		assertEquals(TestConstants.DOC_FIRST_NAME, doctors.get(0).getFirstName());
		assertFalse(doctors.get(0).getRegions().isEmpty());
	}

	@Test
	public final void getById() {
		assertEquals(TestConstants.DOC_FIRST_NAME, service.get(TestConstants.ID).getFirstName());
	}

	// @Test
	// public final void delete() {
	// assertTrue(service.delete(TestConstants.ID));
	// }

}
