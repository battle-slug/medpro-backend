package com.demshin.medpro.test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.context.web.WebAppConfiguration;

import com.demshin.medpro.configuration.MySQLconfiguration;
import com.demshin.medpro.entities.Doctor;
import com.demshin.medpro.entities.Region;
import com.demshin.medpro.entities.Speciality;
import com.demshin.medpro.service.DoctorService;
import com.demshin.medpro.service.RegionService;
import com.demshin.medpro.service.SpecialityService;

@RunWith(SpringJUnit4ClassRunner.class)
@WebAppConfiguration
@ContextConfiguration(classes = MySQLconfiguration.class)
public class DoctorServicePersistenceIntegrationTest {

	@Autowired
	private DoctorService docService;

	@Autowired
	private RegionService regService;

	@Autowired
	private SpecialityService specService;

	@Test
	public final void create() {
		List<Region> regions = regService.getAll();
		List<Speciality> specs = specService.getAll();
		Doctor doctor = new Doctor();
		doctor.setFirstName(TestConstants.DOC_FIRST_NAME);
		doctor.setLastName(TestConstants.DOC_LAST_NAME);
		List<Region> tempRegs = new ArrayList<Region>();
		tempRegs.add(regions.get(0));
		List<Speciality> tempSpecs = new ArrayList<Speciality>();
		tempSpecs.add(specs.get(0));
		doctor.setRegions(tempRegs);
		doctor.setSpecialities(tempSpecs);
		doctor.setDescription("Testdescriptiopn");
		doctor.setHome(true);
		doctor.setKids(true);
		doctor.setPrice(new BigDecimal(23));
		doctor.setRating(0);
		doctor.setCreated(null);
		docService.create(doctor);
	}

	@Test
	public final void getAll() {
		//// List<Doctor> doctors = docService.getAll();
		// assertEquals(TestConstants.DOC_FIRST_NAME,
		//// doctors.get(0).getFirstName());
		// assertFalse(doctors.get(0).getRegions().isEmpty());
	}

	@Test
	public final void getById() {
		// assertEquals(TestConstants.DOC_FIRST_NAME,
		// docService.get(TestConstants.ID).getFirstName());
	}

	@Test
	public final void delete() {
		// assertTrue(docService.delete(TestConstants.ID));
	}

	@Test
	public final void getByRegion() {
		// List<Doctor> doctors =
		// docService.getDoctorsByFilter(TestConstants.ID, null);
		// assertTrue(doctors.size() == 1);
		// assertEquals(TestConstants.ID, doctors.get(0).getDoctor_id());
		// List<Doctor> doctors1 =
		// docService.getDoctorsByRegion(TestConstants.ID-1);
		// assertTrue(doctors1.size() == 1);
		// assertFalse(doctors1.get(0).getDoctor_id().equals(TestConstants.ID));
	}

	@Test
	public final void merge() {
		Doctor doctor = docService.get(13L);
		doctor.setHome(false);
		docService.edit(doctor);
	}

}
