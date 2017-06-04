package com.demshin.medpro.service;

import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.transaction.Transactional;

import com.demshin.medpro.entities.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demshin.medpro.dao.DayDao;
import com.demshin.medpro.dao.DoctorProfileDao;
import com.demshin.medpro.dto.DoctorProfileDTO;
import com.demshin.medpro.exception.IllegalDataException;
import com.demshin.medpro.util.StateType;

@Service
@Transactional
public class DoctorProfileServiceImpl implements DoctorProfileService {
	private static final Logger logger = LoggerFactory.getLogger(DoctorProfileServiceImpl.class);
	@Autowired
	DoctorProfileDao dao;
	@Autowired
	ScheduleService scheduleService;
	@Autowired
	ClinicService clinicService;
	@Autowired
	DoctorBaseService doctorBaseService;
	@Autowired
	ReviewService reviewService;
	@Autowired
	StateService stateService;
	@Autowired
	DoctorService doctorService;
	@Autowired
	DayDao dayDao;

	@Autowired
	AWSUploadingService awsService;

	@Autowired
	CountersService countersService;

	@Override
	public void delete(String doctorProfile_id, String currentClinicId) {
		if (doctorProfile_id != null) {
			Long doctorProfileIdParsed = Long.parseLong(doctorProfile_id);
			logger.info("Marking as deleted DoctorProfile with id {}", doctorProfile_id);
			DoctorProfile doctorProfile = dao.findById(doctorProfileIdParsed);
			if (doctorProfile == null) {
				logger.warn("Doctor profile with id {} not found, nothing to mark as deleted", doctorProfile_id);
			} else {
				Long actualClinicId = doctorProfile.getClinic().getClinic_id();
				if (actualClinicId != Long.parseLong(currentClinicId)) {
					logger.warn("Attempted deleting of doctor profile_id {} by the wrong clinic with id {}, cancelling",
							doctorProfile_id, currentClinicId);
				} else {
					State state = stateService.getByType(StateType.DELETED.getName());
					doctorProfile.setState(state);
					dao.save(doctorProfile);
					logger.info("Marking as deleted DoctorProfile with id {} successful", doctorProfile_id);
				}
			}
		} else {
			logger.warn("Doctor profile_id is null, nothing to mark deleted");
		}

	}

	@Override
	public void saveWithSchedule(DoctorProfileDTO doctorProfileDTO) throws IllegalDataException {
		logger.info("Saving DoctorProfile with id {}", doctorProfileDTO.getDoctorprofile_id());
		try {
			Clinic clinic = clinicService.get(doctorProfileDTO.getClinic_id());
			DoctorBase doctorBase = doctorBaseService.findById(doctorProfileDTO.getDoctor_id());
			doctorProfileDTO.setClinic(clinic);
			doctorProfileDTO.setDoctorBase(doctorBase);
			Long doctorProfileId = doctorProfileDTO.getDoctorprofile_id();
			State state = null;
			if (doctorProfileDTO.getStateName() == null) {
				state = stateService.getByType(StateType.INACTIVE.getName());
			} else {
				state = stateService.getByType(doctorProfileDTO.getStateName());
			}
			doctorProfileDTO.setReviews(new HashSet<Review>(reviewService.getByDoctorProfileId(doctorProfileId)));
			doctorProfileDTO.setState(state);
			doctorProfileDTO.setSpecialitiesInString(getSpecialitiesString(doctorProfileDTO.getSpecialities()));
			DoctorProfile doctorProfile = new DoctorProfile(doctorProfileDTO);

			if (doctorProfileDTO.getImageBase64() != null
					&& !doctorProfileDTO.getImageBase64().isEmpty()) {
				String imageKey;
				String imageBase64 = doctorProfileDTO.getImageBase64();
				try {
					imageKey = awsService.upload(imageBase64);
					doctorProfileDTO.setImage(imageKey);
				} catch (IOException e) {
					logger.info("Error saving image {} for doctor",
							imageBase64.substring(0, Math.max(100, imageBase64.length())));
					IllegalDataException ie = new IllegalDataException();
					ie.addCause("Error saving image for doctor.");
					throw ie;
				}
			}

			dao.save(doctorProfile);
			Schedule schedule = doctorProfileDTO.getSchedule();

			schedule.setDoctorProfile(doctorProfile);
			scheduleService.save(schedule);

			logger.info("Saving DoctorProfile with id {} successful", doctorProfile.getDoctorprofile_id());
		} catch (Exception e) {
			logger.error("Saving DoctorProfile with id {} failed because of exception {}",
					doctorProfileDTO.getDoctorprofile_id(), e.getMessage());
			e.printStackTrace();
			IllegalDataException illegalDataException = new IllegalDataException();
			illegalDataException.addCause(e.getMessage());
			throw illegalDataException;
		}
	}

	@Override
	public void saveWithSchedule(DoctorProfileDTO doctorProfileDTO, String currentClinicId)
			throws IllegalDataException {
		if (doctorProfileDTO == null) {
			logger.warn("doctorProfileDTO is null, nothing to save");
			IllegalDataException illegalDataException = new IllegalDataException();
			illegalDataException.addCause("doctorProfileDTO is null, nothing to save");
			throw illegalDataException;
		}
		DoctorProfile doctorProfileToCheck = dao.findById(doctorProfileDTO.getDoctorprofile_id());
		if (!doctorProfileToCheck.getClinic().getClinic_id().toString().equals(currentClinicId)) {
			logger.warn("Clinic id of doctorProfile with id {} doesn't equal to logged user's clinic id {}, cancelling",
					doctorProfileDTO.getDoctorprofile_id(), currentClinicId);
			IllegalDataException illegalDataException = new IllegalDataException();
			illegalDataException.addCause("doctorProfileDTO is null, nothing to save");
			throw illegalDataException;
		}
		saveWithSchedule(doctorProfileDTO);
	}

	@Override
	public DoctorProfileDTO getDoctorProfileDetails(String doctorProfile_id) {
		DoctorProfileDTO dto = new DoctorProfileDTO();
		Long doctorProfileIdParsed = null;
		if (doctorProfile_id == null) {
			logger.warn("DoctorProfile_id is null, returning");
		} else {
			doctorProfileIdParsed = Long.parseLong(doctorProfile_id);
		}
		DoctorProfile doctorProfile = dao.findById(doctorProfileIdParsed);
		Clinic clinic = doctorProfile.getClinic();
		dto.setDoctorprofile_id(doctorProfile.getDoctorprofile_id());
		dto.setCourses(doctorProfile.getCourses());
		dto.setDescription(doctorProfile.getDescription());
		dto.setEducation(doctorProfile.getEducation());
		dto.setImage(doctorProfile.getImage());
		dto.setDoctor_id(doctorProfile.getDoctorBase().getDoctor_id());
		dto.setHome(doctorProfile.isHome());
		dto.setKids(doctorProfile.isKids());
		dto.setSpecialities(doctorProfile.getSpecialities());
		dto.setFirstName(doctorProfile.getDoctorBase().getFirstName());
		dto.setLastName(doctorProfile.getDoctorBase().getLastName());
		dto.setStartedWorking(doctorProfile.getStartedWorking());
		dto.setPrice(doctorProfile.getPrice());
		dto.setSpecialitiesInString(doctorProfile.getSpecialitiesInString());
		dto.setServices(doctorProfile.getServices());
		dto.setStateName(doctorProfile.getState().getType());
		dto.setClinic_id(clinic.getClinic_id());
		dto.setVacations(doctorProfile.getVacations());
		List<Schedule> schedules = scheduleService.getAllByDoctorProfileId(doctorProfile_id);
		if (schedules.size() > 0) {
			dto.setSchedule(schedules.get(0));
		} else {
			dto.setSchedule(new Schedule());
		}
		List<DayEnriched> allIntervals = dayDao.getAllDayByDoctorId(dto.getDoctor_id());
		dto.setAllIntervals(allIntervals);
		return dto;
	}

	private String getSpecialitiesString(Set<Speciality> specialities) {
		StringBuilder result = new StringBuilder();
		for (Speciality speciality : specialities) {
			result.append(speciality.getSpecName());
			result.append(", ");
		}
		return result.delete(result.length() - 2, result.length()).toString();
	}

	@Override
	public Doctor createWithSchedule(DoctorProfileDTO doctorProfileDTO, String currentClinicId)
			throws IllegalDataException {
		if (doctorProfileDTO == null) {
			logger.warn("doctorProfileDTO is null, nothing to save");
			IllegalDataException illegalDataException = new IllegalDataException();
			illegalDataException.addCause("doctorProfileDTO is null, nothing to save");
			throw illegalDataException;
		}

		try {
			Clinic clinic = clinicService.get(Long.parseLong(currentClinicId));
			Long doctor_id = doctorProfileDTO.getDoctor_id();
			DoctorBase doctorBase = null;
			if (doctor_id > -1) {
				doctorBase = doctorBaseService.findById(doctor_id);
				if (dao.findByDoctorIdAndClinicId(doctor_id, Long.parseLong(currentClinicId)) != null) {
					IllegalDataException illegalDataException = new IllegalDataException();
					illegalDataException.addCause("Profile for this doctor already exists");
					throw illegalDataException;
				}
			} else {
				doctorBase = new DoctorBase();
				doctorBase.setFirstName(doctorProfileDTO.getFirstName());
				doctorBase.setLastName(doctorProfileDTO.getLastName());
				doctorBase.setNif(doctorProfileDTO.getNif());
				doctorBase = doctorBaseService.save(doctorBase);
			}

			doctorProfileDTO.setClinic(clinic);
			doctorProfileDTO.setDoctorBase(doctorBase);
			State state = null;
			if (doctorProfileDTO.getStateName() == null) {
				state = stateService.getByType(StateType.INACTIVE.getName());
			} else {
				state = stateService.getByType(doctorProfileDTO.getStateName());
			}
			doctorProfileDTO.setState(state);
			doctorProfileDTO.setSpecialitiesInString(getSpecialitiesString(doctorProfileDTO.getSpecialities()));
			DoctorProfile doctorProfile = new DoctorProfile(doctorProfileDTO);

			if (doctorProfileDTO.getImageBase64() != null
			    && !doctorProfileDTO.getImageBase64().isEmpty()) {
				String imageKey;
				String imageBase64 = doctorProfileDTO.getImageBase64();
				try {
					imageKey = awsService.upload(imageBase64);
					doctorProfileDTO.setImage(imageKey);
				} catch (IOException e) {
					logger.info("Error saving image {} for doctor",
					        imageBase64.substring(0, Math.max(100, imageBase64.length())));
					IllegalDataException ie = new IllegalDataException();
					ie.addCause("Error saving image for doctor.");
					throw ie;
				}

			}

			doctorProfile = dao.save(doctorProfile);
			Schedule schedule = doctorProfileDTO.getSchedule();
			schedule.setDoctorProfile(doctorProfile);
			scheduleService.save(schedule);
			Doctor result = doctorService.get(doctorBase.getDoctor_id(), doctorProfile.getDoctorprofile_id());

			Counters counters = countersService.get();
			counters.incrementDoctorsNumber();
			countersService.save(counters);

			logger.info("Saving DoctorProfile with id {} successful", doctorProfile.getDoctorprofile_id());
			return result;
		} catch (Exception e) {
			logger.error("Saving DoctorProfile with id {} failed because of exception {}",
					doctorProfileDTO.getDoctorprofile_id(), e.getMessage());
			e.printStackTrace();
			IllegalDataException illegalDataException = new IllegalDataException();
			if (e instanceof IllegalDataException) {
				illegalDataException.addCauses(((IllegalDataException) e).getCauses());
			} else {
				illegalDataException.addCause(e.getMessage());
			}
			throw illegalDataException;
		}

	}

	@Override
	public DoctorProfile get(Long doctorProfileId) {

		return dao.findById(doctorProfileId);
	}

	@Override
	public DoctorProfile save(DoctorProfile doctorProfile) {
		return dao.save(doctorProfile);
	}

	@Override
	public DoctorProfile getByClinicIdDoctorId(Long clinicId, Long doctorId) {
		return dao.findByDoctorIdAndClinicId(clinicId, doctorId);
	}

	@Override
	public List<Option> getAllNamesForClinic(Long clinicId) {
		return dao.getAllNamesForClinic(clinicId);
	}

	@Override
	public DoctorProfileDTO getDoctorProfileDetailsFull(String doctorProfileId) {
		// TODO Auto-generated method stub
		return null;
	}
}
