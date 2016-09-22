package com.demshin.medpro.dao;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.persistence.TypedQuery;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import com.demshin.medpro.controller.ClinicAdminRestController;
import com.demshin.medpro.entities.Speciality;
import com.demshin.medpro.util.SqlQueries;

@Component
@Repository
public class SpecialityDaoImpl implements SpecialityDao {
	private static final Logger logger = LoggerFactory.getLogger(ClinicAdminRestController.class);

	@PersistenceContext
	private EntityManager entityManager;

	public SpecialityDaoImpl() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public void saveSpeciality(Speciality speciality) {
		entityManager.persist(speciality);
		entityManager.flush();
	}

	@Override
	public boolean deleteSpeciality(Speciality speciality) {
		entityManager.remove(speciality);
		entityManager.flush();
		return true;
	}

	@Override
	public Speciality editSpeciality(Speciality speciality) {
		entityManager.merge(speciality);
		entityManager.flush();
		return speciality;
	}

	@Override
	public Speciality findSpeciality(Long id) {
		Speciality speciality = entityManager.find(Speciality.class, id);
		// if (speciality != null) {
		// Hibernate.initialize(speciality.getDescription());
		// }
		return speciality;
	}

	@Override
	public List<Speciality> getAllSpecialities() {
		TypedQuery<Speciality> query = entityManager.createQuery("select e from Speciality e",
		        Speciality.class);
		return query.getResultList();
	}

	@Override
	public List<Long> getByDoctorId(Long doctorId) {
		logger.info("Fetching specialities for doctorId: {}", doctorId);
		List<BigInteger> specialityIds = new ArrayList<>();
		Query query = entityManager.createNativeQuery(SqlQueries.SPECIALITY_IDS_BY_DOCTOR_ID);
		query.setParameter("doctor_id", doctorId);
		try {
			specialityIds = query.getResultList();
		} catch (NoResultException e) {
			logger.info("No specialities found for doctorId {}", doctorId);
		}
		List<Long> result = new ArrayList<>();
		for (BigInteger id : specialityIds) {
			result.add(id.longValue());
		}
		logger.info("Returning {} speciality ids for doctorId: {}", specialityIds.size(), doctorId);
		return result;
	}

}
