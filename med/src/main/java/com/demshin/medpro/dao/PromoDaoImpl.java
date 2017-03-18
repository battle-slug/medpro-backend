package com.demshin.medpro.dao;

import java.math.BigInteger;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.NonUniqueResultException;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.persistence.TemporalType;
import javax.persistence.TypedQuery;
import javax.transaction.Transactional;

import org.hibernate.Hibernate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.demshin.medpro.entities.Promo;
import com.demshin.medpro.util.Constants;
import com.demshin.medpro.util.SqlQueries;
import com.google.common.base.Strings;

@Repository
@Transactional
public class PromoDaoImpl implements PromoDao {

	private static final Logger logger = LoggerFactory.getLogger(PromoDaoImpl.class);

	private static DateFormat DATE_FORMAT_BEGINNING = new SimpleDateFormat("yyyy-MM-dd");
	private static DateFormat DATE_FORMAT_END = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	private static String END_OF_THE_DAY = "%s 23:59:59";

	@PersistenceContext
	protected EntityManager em;

	@Override
	public List<Promo> getBySpecialityAndRegion(Long speciality_id, Long region_id, int pageSize,
	        int pageNumber) {

		final StringBuilder queryString = new StringBuilder(
		        "select distinct p from Promo p join p.specialities ps join p.clinic pc join pc.regions pcr left outer join fetch p.specialities");
		if (region_id != null && speciality_id != null) {
			queryString
			        .append(" where pcr.region_id=:region_id and ps.speciality_id=:speciality_id");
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
		int startRow = pageSize * (pageNumber - 1);
		query.setFirstResult(startRow);
		query.setMaxResults(pageSize);
		return query.getResultList();
	}

	@Override
	public Promo create(Promo promo) {
		em.persist(promo);
		em.flush();
		return promo;
	}

	@Override
	public Promo edit(Promo promo) {
		promo = em.merge(promo);
		em.flush();
		return promo;
	}

	@Override
	public List<Promo> getByClinicAndSpeciality(Long clinic_id, Long speciality_id) {
		final StringBuilder queryString = new StringBuilder(
		        "select distinct p from Promo p join p.specialities ps join p.clinic pc left outer join fetch p.specialities");
		if (clinic_id != null && speciality_id != null) {
			queryString
			        .append(" where pc.clinic_id=:clinic_id and ps.speciality_id=:speciality_id");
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

	@Override
	public List<Promo> getByFilter(Long clinicId, Long specialityId, String beginning, String end,
	        String state,
	        String orderBy, Integer pageNumber, Integer pageSize) {
		StringBuilder queryString = buildRequestForFilter(clinicId, specialityId, beginning, end,
		        state);
		logger.info(
		        "Fetching discounts for filter: specialityId {}, beginning: {}, end: {}, state: {}, page: {}, orderBy: {}",
		        specialityId, beginning, end, state, pageNumber, orderBy);

		List<Promo> promos = new ArrayList<>();

		if ("validToAsc".equals(orderBy)) {
			queryString.append(SqlQueries.CLINIC_ADMIN_DISCOUNTS_ORDER_BY_VALID_TO_CLAUSE_ASC);
		} else if ("validToDesc".equals(orderBy)) {
			queryString.append(SqlQueries.CLINIC_ADMIN_DISCOUNTS_ORDER_BY_VALID_TO_CLAUSE_DESC);
		}

		Query query = em.createNativeQuery(queryString.toString(), Promo.class);

		if (clinicId != null && clinicId > -1) {
			query.setParameter("clinicId", clinicId);
		}

		if (specialityId != null && specialityId > -1) {
			query.setParameter("specialityId", specialityId);
		}

		if (!Strings.isNullOrEmpty(beginning) && !Constants.ALL.equals(beginning)) {
			Calendar cal = Calendar.getInstance();
			try {
				cal.setTime(DATE_FORMAT_BEGINNING.parse(beginning));
			} catch (ParseException e) {
				logger.error("Start date {} for filter cannot be parsed.", beginning);
				e.printStackTrace();
			}
			query.setParameter("startDate", cal, TemporalType.DATE);
		}

		if (!Strings.isNullOrEmpty(end) && !Constants.ALL.equals(end)) {
			Calendar cal = Calendar.getInstance();

			try {
				cal.setTime(DATE_FORMAT_END.parse(String.format(END_OF_THE_DAY, end)));
			} catch (ParseException e) {
				logger.error("End date {} for filter cannot be parsed.", end);
				e.printStackTrace();
			}
			query.setParameter("endDate", cal, TemporalType.TIMESTAMP);
		}

		if (!Strings.isNullOrEmpty(state) && !Constants.ALL.equals(state)) {
			query.setParameter("state", state);
		}

		if (pageSize != null && pageNumber != null) {
			int startRow = pageSize * (pageNumber - 1);
			query.setFirstResult(startRow);
			query.setMaxResults(pageSize);
		}

		try {
			promos = query.getResultList();

			logger.info(
			        "Returning {} discounts for filter: specialityId {}, beginning: {}, end: {}, state: {}, page: {}, orderBy: {}",
			        promos.size(), specialityId, beginning, end, state, pageNumber, orderBy);
		} catch (NoResultException e) {
			logger.info(
			        "No discounts for filter: specialityId {}, beginning: {}, end: {}, state: {}, page: {}, orderBy: {}",
			        specialityId, beginning, end, state, pageNumber, orderBy);
		}
		return promos;
	}

	@Override
	public long countByFilter(Long clinicId, Long specialityId, String beginning, String end,
	        String state) {
		StringBuilder queryBuilder = new StringBuilder("select count(*) from (")
		        .append(buildRequestForFilter(clinicId, specialityId, beginning, end, state))
		        .append(") lsr");
		Query query = em.createNativeQuery(queryBuilder.toString());
		
		if (clinicId != null && clinicId > -1) {
			query.setParameter("clinicId", clinicId);
		}
		
		if (specialityId != null && specialityId > -1) {
			query.setParameter("specialityId", specialityId);
		}

		if (!Strings.isNullOrEmpty(beginning) && !Constants.ALL.equals(beginning)) {
			Calendar cal = Calendar.getInstance();
			try {
				cal.setTime(DATE_FORMAT_BEGINNING.parse(beginning));
			} catch (ParseException e) {
				logger.error("Start date {} for filter cannot be parsed.", beginning);
				e.printStackTrace();
			}
			query.setParameter("startDate", cal, TemporalType.DATE);
		}

		if (!Strings.isNullOrEmpty(end) && !Constants.ALL.equals(end)) {
			Calendar cal = Calendar.getInstance();
			try {
				cal.setTime(DATE_FORMAT_END.parse(String.format(END_OF_THE_DAY, end)));
			} catch (ParseException e) {
				logger.error("End date {} for filter cannot be parsed.", end);
				e.printStackTrace();
			}
			query.setParameter("endDate", cal, TemporalType.TIMESTAMP);
		}

		if (!Strings.isNullOrEmpty(state) && !Constants.ALL.equals(state)) {
			query.setParameter("state", state);
		}

		BigInteger count = BigInteger.valueOf(0L);
		try {
			count = (BigInteger) query.getSingleResult();
			logger.info("Counted {} reviews for filter.", count);
		} catch (NoResultException | NonUniqueResultException e) {
			logger.info("Error, wrong number of rows found.");
		}
		return count.intValue();
	}

	private StringBuilder buildRequestForFilter(Long clinicId, Long specialityId, String beginning,
	        String end,
	        String state) {

		StringBuilder discountQueryBuilder = new StringBuilder(SqlQueries.CLINIC_ADMIN_DISCOUNTS);

		boolean whereSet = false;

		if (clinicId != null && clinicId > -1) {
			discountQueryBuilder.append(" where ");
			whereSet = true;
			discountQueryBuilder.append(SqlQueries.CLINIC_ADMIN_DISCOUNTS_CLINIC_ID_CONDITION);
		}

		if (!Strings.isNullOrEmpty(state) && !Constants.ALL.equals(state)) {
			if (whereSet) {
				discountQueryBuilder.append(" and ");
			} else {
				discountQueryBuilder.append(" where ");
				whereSet = true;
			}
			discountQueryBuilder.append(SqlQueries.CLINIC_ADMIN_DISCOUNTS_STATE_CONDITION);
		} else {
			if (whereSet) {
				discountQueryBuilder.append(" and ");
			} else {
				discountQueryBuilder.append(" where ");
				whereSet = true;
			}
			discountQueryBuilder.append(SqlQueries.CLINIC_ADMIN_DISCOUNTS_NO_STATE_CONDITION);
		}
		if (specialityId != null && specialityId > -1) {
			if (whereSet) {
				discountQueryBuilder.append(" and ");
			} else {
				discountQueryBuilder.append(" where ");
				whereSet = true;
			}
			discountQueryBuilder.append(SqlQueries.CLINIC_ADMIN_DISCOUNTS_SPECIALITY_CLAUSE);
		}

		if (!Strings.isNullOrEmpty(beginning) && !Constants.ALL.equals(beginning)) {
			if (whereSet) {
				discountQueryBuilder.append(" and ");
			} else {
				discountQueryBuilder.append(" where ");
				whereSet = true;
			}
			discountQueryBuilder
			        .append(SqlQueries.CLINIC_ADMIN_DISCOUNTS_START_VALID_TO_DATE_CLAUSE);
		}

		if (!Strings.isNullOrEmpty(end) && !Constants.ALL.equals(end)) {
			if (whereSet) {
				discountQueryBuilder.append(" and ");

			} else {
				discountQueryBuilder.append(" where ");
				whereSet = true;
			}
			discountQueryBuilder.append(SqlQueries.CLINIC_ADMIN_DISCOUNTS_END_VALID_TO_DATE_CLAUSE);
		}
		return discountQueryBuilder;
	}

	@Override
	public Promo get(Long id) {
		Promo promo = em.find(Promo.class, id);
		Hibernate.initialize(promo.getSpecialities());
		return promo;
	}

}
