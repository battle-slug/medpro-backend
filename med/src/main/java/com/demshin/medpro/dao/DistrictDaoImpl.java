package com.demshin.medpro.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import com.demshin.medpro.entities.District;

@Component
@Repository
public class DistrictDaoImpl implements DistrictDao {
	@PersistenceContext
	private EntityManager entityManager;
	
	public DistrictDaoImpl() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public void saveDistrict(District district) {
		entityManager.persist(district);
		entityManager.flush();
	}

	@Override
	public boolean deleteDistrict(District district) {
		entityManager.remove(district);
		entityManager.flush();
		return true;
	}

	@Override
	public District editDistrict(District district) {
		entityManager.merge(district);
		entityManager.flush();
		return district;
	}

	@Override
	public District findDistrict(Long id) {
		return entityManager.find(District.class, id);
	}

	@Override
	public List<District> getAllDistricts() {
		TypedQuery<District> query = entityManager.createQuery("select distinct e from District e left outer join fetch e.regions", District.class);
		return query.getResultList();
	}

	public EntityManager getEntityManager() {
		return entityManager;
	}

	public void setEntityManager(EntityManager entityManager) {
		this.entityManager = entityManager;
	}

	@Override
	public District getByRegion(Long id) {
		TypedQuery<District> query = entityManager.createQuery("select distinct e from District e left outer join fetch e.regions where region_id=:region_id", District.class);
		query.setParameter("region_id", id);
		return query.getSingleResult();
	}

}
