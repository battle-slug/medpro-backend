package com.demshin.medpro;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.context.web.WebAppConfiguration;

import com.demshin.medpro.configuration.MySQLconfiguration;
import com.demshin.medpro.entities.Speciality;
import com.demshin.medpro.service.SpecialityService;

@RunWith(SpringJUnit4ClassRunner.class)
@WebAppConfiguration
@ContextConfiguration(classes = MySQLconfiguration.class)
public class SpecialityServicePersistenceIntegrationTest {
	
	@Autowired
	private SpecialityService service;

	private Long ID=1L;
	private String SPEC_NAME="TestSpeciality";
	
	@Test
	public final void create() {
		service.create(new Speciality(SPEC_NAME));
	}
	
	@Test
	public final void getAll() {
		assertFalse(service.getAll().isEmpty());
	}
	
	@Test
	public final void getById() {
		assertEquals(SPEC_NAME, service.get(ID).getSpecName());
	}
	
	@Test
	public final void delete() {
		assertTrue(service.delete(ID));
	}

}
