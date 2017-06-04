package com.demshin.medpro.service;

import java.util.List;
import java.util.Map;

import com.demshin.medpro.entities.Appointment;
import com.demshin.medpro.exception.IllegalDataException;

public interface AppointmentService {

	public List<Appointment> getByDoctorProfileMonth(String doctorProfileId, int monthNumber,
	        int year);

    Appointment edit(Appointment appointment, Long clinicId) throws IllegalDataException;

    public Appointment create(Appointment appointment) throws IllegalDataException;

	public Map<String, Object> getByFilter(Long clinicId, Long doctorProfileId, String name,
	        Long specialityId, String phone, String state, String orderBy,
	        int pageNumber, String beginning, String end);

	public Appointment get(Long id, Long requestedByClinicId, Boolean isAdmin) throws IllegalDataException;

	public Appointment get(Long id);

	public void cancel(Long appointmentId, Long clinicId, String username);

	public void markAsVisitedAndSendReviewRequest(Long currentClinicId, Long id)
	        throws IllegalDataException;

	public long getClinicIdForAppointment(Long id) throws IllegalDataException;
}
