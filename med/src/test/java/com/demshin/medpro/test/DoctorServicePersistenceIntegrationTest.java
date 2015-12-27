//package com.demshin.medpro.test;
//
//import java.math.BigDecimal;
//import java.time.LocalDate;
//import java.time.ZoneId;
//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.Date;
//import java.util.List;
//
//import org.junit.Test;
//import org.junit.runner.RunWith;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.test.context.ContextConfiguration;
//import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
//import org.springframework.test.context.web.WebAppConfiguration;
//
//import com.demshin.medpro.configuration.MySQLconfiguration;
//import com.demshin.medpro.entities.Day;
//import com.demshin.medpro.entities.Doctor;
//import com.demshin.medpro.entities.Region;
//import com.demshin.medpro.entities.Schedule;
//import com.demshin.medpro.entities.Span;
//import com.demshin.medpro.entities.Speciality;
//import com.demshin.medpro.entities.Vacation;
//import com.demshin.medpro.entities.Week;
//import com.demshin.medpro.service.DoctorService;
//import com.demshin.medpro.service.RegionService;
//import com.demshin.medpro.service.SpecialityService;
//
//@RunWith(SpringJUnit4ClassRunner.class)
//@WebAppConfiguration
//@ContextConfiguration(classes = MySQLconfiguration.class)
//public class DoctorServicePersistenceIntegrationTest {
//
//	@Autowired
//	private DoctorService docService;
//
//	@Autowired
//	private RegionService regService;
//
//	@Autowired
//	private SpecialityService specService;
//
//	@Test
//	public final void create() {
//		List<Region> regions = regService.getAll();
//		List<Speciality> specs = specService.getAll();
//		Doctor doctor = new Doctor();
//		doctor.setFirstName(TestConstants.DOC_FIRST_NAME);
//		doctor.setLastName(TestConstants.DOC_LAST_NAME);
//		List<Region> tempRegs = new ArrayList<Region>();
//		tempRegs.add(regions.get(0));
//		List<Speciality> tempSpecs = new ArrayList<Speciality>();
//		tempSpecs.add(specs.get(0));
////		doctor.setRegions(tempRegs);
////		doctor.setSpecialities(tempSpecs);
//		doctor.setDescription("Testdescriptiopn");
//		doctor.setHome(true);
//		doctor.setKids(true);
//		doctor.setPrice(new BigDecimal(23));
//		doctor.setRating(0);
//		Schedule schedule = new Schedule();
//		List<Schedule> schedules = new ArrayList<Schedule>();
//		schedules.add(schedule);
//		List<Vacation> vacations = new ArrayList<Vacation>();
//		LocalDate vstart = LocalDate.of(2016, 1, 14);
//		LocalDate vend = LocalDate.of(2016, 1, 28);
//		Vacation vacation = new Vacation(Date.from(vstart.atStartOfDay(ZoneId.systemDefault()).toInstant()),
//				Date.from(vend.atStartOfDay(ZoneId.systemDefault()).toInstant()));
//		vacations.add(vacation);
//		List<Day> daysOdd = Arrays.asList(new Day[7]);
//		Day dayOdd = new Day();
//		List<Span> spans = new ArrayList<Span>();
//		Span span1 = new Span("09:30-10:00", "09:30", "10:00");
//		Span span2 = new Span("10:30-11:00", "10:30", "11:00");
//		Span span3 = new Span("11:00-11:30", "11:00", "11:30");
//		spans.add(span1);
//		spans.add(span2);
//		spans.add(span3);
//		dayOdd.setDayNumber(2);
//		dayOdd.setSpans(spans);
//		daysOdd.set(2, dayOdd);
//		
//		List<Day> daysEven = Arrays.asList(new Day[7]);
//		Day dayEven = new Day();
//		List<Span> spansEven = new ArrayList<Span>();
//		Span span22 = new Span("10:15-11:15", "10:15", "11:15");
//		Span span33 = new Span("11:15-12:15", "11:15", "12:15");
//		spansEven.add(span22);
//		spansEven.add(span33);
//		dayEven.setDayNumber(2);
//		dayEven.setSpans(spansEven);
//		daysEven.set(2, dayEven);
////		schedule.setWeekEven(daysEven);
////		schedule.setWeekOdd(daysOdd);
////		schedule.setVacations(vacations);
////		doctor.setSchedules(schedules);
//
//		docService.create(doctor);
//	}
//
//	@Test
//	public final void getAll() {
//		//// List<Doctor> doctors = docService.getAll();
//		// assertEquals(TestConstants.DOC_FIRST_NAME,
//		//// doctors.get(0).getFirstName());
//		// assertFalse(doctors.get(0).getRegions().isEmpty());
//	}
//
//	@Test
//	public final void getById() {
//		// assertEquals(TestConstants.DOC_FIRST_NAME,
//		// docService.get(TestConstants.ID).getFirstName());
//	}
//
//	@Test
//	public final void delete() {
//		// assertTrue(docService.delete(TestConstants.ID));
//	}
//
//	@Test
//	public final void getByRegion() {
//		// List<Doctor> doctors =
//		// docService.getDoctorsByFilter(TestConstants.ID, null);
//		// assertTrue(doctors.size() == 1);
//		// assertEquals(TestConstants.ID, doctors.get(0).getDoctor_id());
//		// List<Doctor> doctors1 =
//		// docService.getDoctorsByRegion(TestConstants.ID-1);
//		// assertTrue(doctors1.size() == 1);
//		// assertFalse(doctors1.get(0).getDoctor_id().equals(TestConstants.ID));
//	}
//
//	@Test
//	public final void merge() {
//		Doctor doctor = docService.get(13L);
//		doctor.setHome(false);
//		docService.edit(doctor);
//	}
//
//}
