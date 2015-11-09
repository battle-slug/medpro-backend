package com.demshin.medpro.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import com.demshin.medpro.entities.Doctor;

@Component
@Repository
public class DoctorDaoImpl implements DoctorDao {

	@PersistenceContext
	EntityManager entityManager;

	public DoctorDaoImpl() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public void saveDoctor(Doctor doctor) {
		entityManager.persist(doctor);
	}

	@Override
	public boolean deleteDoctor(Doctor doctor) {
		entityManager.remove(doctor);
		return true;
	}

	@Override
	public Doctor editDoctor(Doctor doctor) {
		entityManager.merge(doctor);
		return doctor;
	}

	@Override
	public Doctor findDoctor(Long id) {
		return entityManager.find(Doctor.class, id);
	}

	@Override
	public List<Doctor> getAllDoctors(int pageSize, int pageNumber) {
		TypedQuery<Doctor> query = entityManager.createQuery("select e from Doctor e", Doctor.class);
		int startRow = pageSize*(pageNumber-1);
		query.setFirstResult(startRow);
		query.setMaxResults(pageSize);
		return query.getResultList();
	}

	public EntityManager getEntityManager() {
		return entityManager;
	}

	public void setEntityManager(EntityManager entityManager) {
		this.entityManager = entityManager;
	}

	@Override
	public List<Doctor> getDoctorsByRegion(Long region_id, int pageSize, int pageNumber) {
		// CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		// CriteriaQuery<Doctor> criteria = cb.createQuery(Doctor.class);
		// Root<Doctor> doctorRoot = criteria.from(Doctor.class);
		// Join regionJoin = doctorRoot.join("regions");
		// Predicate predicate =
		// cb.equal(doctorRoot.join("regions").get("region_id"), region_id);
		// criteria.where(predicate);
		// Query query = entityManager.createQuery(criteria);
		// return query.getResultList();

		TypedQuery<Doctor> query = entityManager
				.createQuery("select d from Doctor d join d.regions r where r.region_id=:region_id", Doctor.class);
		query.setParameter("region_id", region_id);
		return query.getResultList();
	}



	@Override
	public List<Doctor> getDoctorsBySpeciality(Long speciality_id) {
		TypedQuery<Doctor> query = entityManager.createQuery(
				"select d from Doctor d join d.specialities s where s.speciality_id=:speciality_id", Doctor.class);
		query.setParameter("speciality_id", speciality_id);
		return query.getResultList();
	}

	@Override
	public List<Doctor> getDoctorsByRegionAndSpeciality(Long region_id, Long speciality_id, int pageSize, int pageNumber) {
		TypedQuery<Doctor> query = entityManager.createQuery(
				"select d from Doctor d join d.regions r join d.specialities s where r.region_id=:region_id and s.speciality_id=:speciality_id",
				Doctor.class);
		query.setParameter("region_id", region_id);
		query.setParameter("speciality_id", speciality_id);
		return query.getResultList();
	}

	@Override
	public int getCount() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int getCountByRegion(Long region_id) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int getCountBySpeciality(Long speciality_id) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int getCountByRegionAndSpeciality(Long region_id, Long speciality_id) {
		// TODO Auto-generated method stub
		return 0;
	}

}
