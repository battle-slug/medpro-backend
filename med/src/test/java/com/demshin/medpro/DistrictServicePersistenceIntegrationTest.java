package com.demshin.medpro;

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
import com.demshin.medpro.entities.District;
import com.demshin.medpro.entities.Region;
import com.demshin.medpro.service.DistrictService;

@RunWith(SpringJUnit4ClassRunner.class)
@WebAppConfiguration
@ContextConfiguration(classes = MySQLconfiguration.class)

public class DistrictServicePersistenceIntegrationTest {
	
	private Long ID=1L;
	private String DIST_NAME="TestDistrict";
	private String REG_1_NAME="region 1 TestDistrict";
	private String REG_2_NAME="region  TestDistrict";
	
	@Autowired
	private DistrictService distService;


	@Test
	public final void create() {
		Region region1 = new Region(REG_1_NAME);
		Region region2 = new Region(REG_2_NAME);
		List<Region> regs = new ArrayList<Region>();
		regs.add(region1); 
		regs.add(region2);
		District district = new District(DIST_NAME);
		district.setRegions(regs);
		distService.create(district);
	}
	
	@Test
	public final void getAll() {
		List<District> districts = distService.getAll();
		assertEquals(DIST_NAME, districts.get(0).getDistName());
		assertFalse(districts.get(0).getRegions().isEmpty());
	}
	
	@Test
	public final void getById() {
		assertEquals(DIST_NAME, distService.get(ID).getDistName());
	}
	
	@Test
	public final void delete() {
		assertTrue(distService.delete(ID));
	}

}
