//package com.demshin.medpro.test;
//
//import static org.junit.Assert.assertEquals;
//import static org.junit.Assert.assertFalse;
//import static org.junit.Assert.assertTrue;
//
//import org.junit.Test;
//import org.junit.runner.RunWith;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.test.context.ContextConfiguration;
//import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
//import org.springframework.test.context.web.WebAppConfiguration;
//
//import com.demshin.medpro.configuration.MySQLconfiguration;
//import com.demshin.medpro.entities.Region;
//import com.demshin.medpro.service.RegionService;
//
//@RunWith(SpringJUnit4ClassRunner.class)
//@WebAppConfiguration
//@ContextConfiguration(classes = MySQLconfiguration.class)
//
//public class RegionServicePersistenceIntegrationTest {
//	
//	@Autowired
//	private RegionService service;
//
//
//	@Test
//	public final void create() {
//		Region region1 = new Region(TestConstants.REG_1_NAME);
//		Region region2 = new Region(TestConstants.REG_2_NAME);
//		service.create(region1);
//		service.create(region2);
//	}
//	
//	@Test
//	public final void getAll() {
//		assertFalse(service.getAll().isEmpty());
//	}
//	
//	@Test
//	public final void getById() {
//		assertEquals(TestConstants.REG_1_NAME, service.get(TestConstants.ID).getRegName());
//	}
//	
////	@Test
//	public final void delete() {
//		assertTrue(service.delete(TestConstants.ID));
//	}
//
//}
