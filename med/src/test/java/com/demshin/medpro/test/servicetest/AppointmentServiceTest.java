package com.demshin.medpro.test.servicetest;

import static org.junit.Assert.assertNotNull;
import static org.mockito.Mockito.atLeastOnce;
import static org.mockito.Mockito.verify;

import java.util.List;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.runners.MockitoJUnitRunner;
import org.springframework.test.context.web.WebAppConfiguration;

import com.demshin.medpro.dao.AppointmentDao;
import com.demshin.medpro.entities.Appointment;
import com.demshin.medpro.service.AppointmentService;
import com.demshin.medpro.service.AppointmentServiceImpl;

@RunWith(MockitoJUnitRunner.class)
@WebAppConfiguration

public class AppointmentServiceTest {

	@Mock
	AppointmentDao dao;

	@InjectMocks
	private AppointmentService service = new AppointmentServiceImpl();

	@Test
	public final void getAllByDoctorAndClinic() {

		List<Appointment> apps = service.getAllByDoctorAndClinic("1", "1");
		assertNotNull("List of appointments should not be null",apps);
		verify(dao, atLeastOnce()).getAllByDoctorAndClinic(1L, 1L);
	}

}
