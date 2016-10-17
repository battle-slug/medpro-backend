package com.demshin.medpro.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.persistence.TypedQuery;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.demshin.medpro.entities.DoctorProfile;
import com.demshin.medpro.entities.Option;
import com.demshin.medpro.util.StateType;

@Repository
public class DoctorProfileDaoImpl implements DoctorProfileDao {
	private static final Logger logger = LoggerFactory.getLogger(DoctorProfileDaoImpl.class);

	@PersistenceContext
	private EntityManager entityManager;

	@Override
	public DoctorProfile save(DoctorProfile doctorProfile) {
		DoctorProfile managedDoctorProfile = doctorProfile;
		if (doctorProfile != null) {
			logger.info("Saving new Doctor Profile");
			managedDoctorProfile = entityManager.merge(doctorProfile);
			entityManager.flush();
			logger.info("Saving new Doctor Profile success");
		} else {
			logger.warn("Doctor Profile is null, nothing to save");
		}
		return managedDoctorProfile;
	}

	@Override
	public void delete(DoctorProfile doctorProfile) {
		if (doctorProfile != null) {
			logger.info("Deleting Doctor Profile with id {} from database",
			        doctorProfile.getDoctorprofile_id());
			entityManager.remove(doctorProfile);
			logger.info("Deleting Doctor Profile with id {} from database successful",
			        doctorProfile.getDoctorprofile_id());
		} else {
			logger.warn("Doctor Profile is null, nothing to remove from database");
		}
	}

	@Override
	public DoctorProfile findById(Long doctorprofile_id) {
		DoctorProfile result = new DoctorProfile();
		if (doctorprofile_id == null) {
			logger.warn("doctorProfile_id is null, nothing to fetch");
			return result;
		}
		try {
			TypedQuery<DoctorProfile> query = entityManager.createQuery(
			        "select d from DoctorProfile d join fetch d.state ds join fetch d.specialities join fetch d.clinic where d.doctorprofile_id=:doctorprofile_id and ds.type!=:stateType",
			        DoctorProfile.class);
			query.setParameter("doctorprofile_id", doctorprofile_id);
			query.setParameter("stateType", StateType.DELETED.getName());
			result = query.getSingleResult();
		} catch (NoResultException ex) {
			logger.warn("Error fetching profile with doctorProfile_id {}: No profile found",
			        doctorprofile_id);
		}
		return result;
	}

	@Override
	public DoctorProfile findByDoctorIdAndClinicId(Long clinicId, Long doctorId) {
		logger.info("Fetching doctor profile for doctor_id {}, clinic_id {}", doctorId, clinicId);
		DoctorProfile result = null;
		if (doctorId == null || clinicId == null) {
			logger.info(
			        "doctor_id or clinic_id is null, nothing to fetch: doctor_id: {}, clinic_id: {}",
			        doctorId, clinicId);

		} else {
			try {
				TypedQuery<DoctorProfile> query = entityManager.createQuery(
				        "select d from DoctorProfile d join d.state ds join d.doctorBase ddb join d.clinic dc where ds.type!=:stateType and ddb.doctor_id=:doctor_id and dc.clinic_id=:clinic_id",
				        DoctorProfile.class);
				query.setParameter("doctor_id", doctorId);
				query.setParameter("clinic_id", clinicId);
				query.setParameter("stateType", StateType.DELETED.getName());
				result = query.getSingleResult();
			} catch (NoResultException ex) {
				logger.info(
				        "Error fetching profile with doctor_id {} and clinic_id {}: No profile found",
				        doctorId, clinicId);
			}
		}
		if (result != null) {
			logger.info("Found doctor profile with id {} for doctor_id {}, clinic_id {}",
			        result.getDoctorprofile_id(), doctorId, clinicId);
		}
		return result;
	}

	@Override
	public List<Option> getAllNamesForClinic(Long clinicId) {
		logger.info("Fetching doctor profile options for clinic_id {}", clinicId);
		List<Option> result = new ArrayList<>();
		if (clinicId == null) {
			logger.info("clinic_id is null, nothing to fetch: clinic_id: {}");
		} else {
			try {
				Query query = entityManager.createNativeQuery(
				        "select doctorprofile_id id, doctorprofile_id value, concat(firstname,' ', lastname) label from doctorprofile join doctor on doctorprofile.doctorBase_doctor_id = doctor.doctor_id join state on doctorprofile.`state_id`= state.state_id where state.type != 'deleted' and clinic_id=:clinic_id",
				        Option.class);
				query.setParameter("clinic_id", clinicId);
				result = query.getResultList();
			} catch (NoResultException ex) {
				logger.info("Error fetching doctor profiles for clinic_id {}: No profiles found",
				        clinicId);
			}
		}
		logger.info("Returning {} doctor profiles fir clinic_id {}", result.size(), clinicId);
		return result;
	}
}
