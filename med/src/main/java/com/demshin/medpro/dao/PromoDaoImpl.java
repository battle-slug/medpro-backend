package com.demshin.medpro.dao;

import java.math.BigInteger;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.persistence.TypedQuery;

import org.springframework.stereotype.Repository;

import com.demshin.medpro.entities.Promo;

@Repository
public class PromoDaoImpl implements PromoDao {
	@PersistenceContext
	protected EntityManager em;

	@Override
	public List<Promo> getBySpecialityAndRegion(Long speciality_id, Long region_id, int pageSize, int pageNumber) {

		final StringBuilder queryString = new StringBuilder(
				"select distinct p from Promo p join p.specialities ps join p.clinic pc join pc.regions pcr left outer join fetch p.specialities");
		if (region_id != null && speciality_id != null) {
			queryString.append(" where pcr.region_id=:region_id and ps.speciality_id=:speciality_id");
		} else if (region_id != null && speciality_id == null) {
			queryString.append(" where pcr.region_id=:region_id");
		} else if (region_id == null && speciality_id != null) {
			queryString.append(" where ps.speciality_id=:speciality_id");
		}
		final TypedQuery<Promo> query = em.createQuery(queryString.toString(), Promo.class);
		if (region_id != null && speciality_id != null) {
			query.setParameter("region_id", region_id);
			query.setParameter("speciality_id", speciality_id);
		} else if (region_id != null && speciality_id == null) {
			query.setParameter("region_id", region_id);
		} else if (region_id == null && speciality_id != null) {
			query.setParameter("speciality_id", speciality_id);
		}
		if (pageNumber>0 && pageSize>0) {
			int startRow = pageSize * (pageNumber - 1);
			query.setFirstResult(startRow);
			query.setMaxResults(pageSize);
		}
		return query.getResultList();
	}

	@Override
	public Promo create(Promo promo) {
		em.persist(promo);
		return promo;
	}

	@Override
	public Promo edit(Promo promo) {
		em.merge(promo);
		return promo;
	}

	@Override
	public List<Promo> getByClinicAndSpeciality(Long clinic_id, Long speciality_id) {
		final StringBuilder queryString = new StringBuilder(
				"select distinct p from Promo p join p.specialities ps join p.clinic pc left outer join fetch p.specialities");
		if (clinic_id != null && speciality_id != null) {
			queryString.append(" where pc.clinic_id=:clinic_id and ps.speciality_id=:speciality_id");
		} else if (clinic_id != null && speciality_id == null) {
			queryString.append(" where pc.clinic_id=:clinic_id");
		} else if (clinic_id == null && speciality_id != null) {
			queryString.append(" where ps.speciality_id=:speciality_id");
		}
		final TypedQuery<Promo> query = em.createQuery(queryString.toString(), Promo.class);
		if (clinic_id != null && speciality_id != null) {
			query.setParameter("clinic_id", clinic_id);
			query.setParameter("speciality_id", speciality_id);
		} else if (clinic_id != null && speciality_id == null) {
			query.setParameter("clinic_id", clinic_id);
		} else if (clinic_id == null && speciality_id != null) {
			query.setParameter("speciality_id", speciality_id);
		}
		return query.getResultList();
	}

	@Override
	public long countBySpecialityAndRegion(Long speciality_id, Long region_id) {
		final StringBuilder queryString = new StringBuilder(
				"select count(*) from (select distinct promo.promo_id from promo join promo_speciality on promo.promo_id=promo_speciality.promo_id join clinic on promo.clinic_id=clinic.clinic_id join clinic_region on clinic.clinic_id=clinic_region.clinic_id");
		if (region_id != null && speciality_id != null) {
			queryString.append("  where speciality_id=:speciality_id and region_id=:region_id");
		} else if (region_id != null && speciality_id == null) {
			queryString.append(" where region_id=:region_id");
		} else if (region_id == null && speciality_id != null) {
			queryString.append(" where speciality_id=:speciality_id");
		}
		queryString.append(" ) as select1");
		final Query query = em.createNativeQuery(queryString.toString());
		if (region_id != null && speciality_id != null) {
			query.setParameter("region_id", region_id);
			query.setParameter("speciality_id", speciality_id);
		} else if (region_id != null && speciality_id == null) {
			query.setParameter("region_id", region_id);
		} else if (region_id == null && speciality_id != null) {
			query.setParameter("speciality_id", speciality_id);
		}
		BigInteger count = (BigInteger) query.getSingleResult();
		return count.longValue();
	}

}
