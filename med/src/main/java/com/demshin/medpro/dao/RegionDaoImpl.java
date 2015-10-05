package com.demshin.medpro.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import com.demshin.medpro.entities.Region;

@Component
@Repository
public class RegionDaoImpl implements RegionDao {

	@PersistenceContext
	private EntityManager entityManager;
	
	@Override
	public void saveRegion(Region region) {
		entityManager.persist(region);
		entityManager.flush();
		
	}

	@Override
	public boolean deleteRegion(Region region) {
		entityManager.remove(region);
		return true;
	}

	@Override
	public Region editRegion(Region region) {
		entityManager.merge(region);
		return region;
	}

	@Override
	public Region findRegion(Long id) {
		Region region = entityManager.find(Region.class, id);
		return region;
	}

	@Override
	public List<Region> getAllRegions() {
		TypedQuery<Region> query = entityManager.createQuery("select e from Region e", Region.class);
		return query.getResultList();
	}

	public EntityManager getEntityManager() {
		return entityManager;
	}

	public void setEntityManager(EntityManager entityManager) {
		this.entityManager = entityManager;
	}

}
