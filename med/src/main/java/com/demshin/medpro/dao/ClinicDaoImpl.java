package com.demshin.medpro.dao;

import java.math.BigInteger;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.*;

import com.demshin.medpro.entities.ClinicSearchResultShort;
import org.hibernate.Hibernate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.demshin.medpro.entities.Clinic;
import com.demshin.medpro.entities.ClinicSuperuser;
import com.demshin.medpro.util.Constants;
import com.demshin.medpro.util.SqlQueries;
import com.demshin.medpro.util.StateType;

@Repository
public class ClinicDaoImpl implements ClinicDao {

	private static final Logger logger = LoggerFactory.getLogger(ClinicDaoImpl.class);

    @PersistenceContext
    protected EntityManager em;

	@Override
	public Clinic find(Long id) {
		logger.info("Fetching clinic with id {}", id);
		TypedQuery<Clinic> query = em.createQuery(
		        "select distinct e from Clinic e left outer join fetch e.specialities left outer join fetch e.promos left outer join fetch e.regions left outer join fetch e.insuranceCompanies where e.clinic_id=:clinic_id",
		        Clinic.class);
		query.setParameter("clinic_id", id);
		Clinic clinic = null;
		try {
			clinic = query.getSingleResult();
			logger.info("Found clinic with id {}, returning", id);
		} catch (NoResultException e) {
			logger.warn("Clinic with id {}, not found", id);
		}
		return clinic;
	}

	@Override
	public Clinic findLazy(Long id) {
		logger.info("Fetching lazy clinic with id {}", id);
		Clinic clinic = null;

		clinic = em.find(Clinic.class, id);
		if (clinic != null) {
			Hibernate.initialize(clinic.getAccountType());
			Hibernate.initialize(clinic.getState());
			Hibernate.initialize(clinic.getInsuranceCompanies());
			Hibernate.initialize(clinic.getSpecialities());
			logger.info("Found lazy clinic with id {}, returning", id);
		} else {
			logger.warn("Clinic lazy with id {}, not found", id);
		}
		return clinic;
	}

	@Override
	public List<ClinicSuperuser> getListForSuperuser(Map<String, Object> params) {
		logger.info("Fetching ClinicSuperuser");

		List<ClinicSuperuser> clinics = new ArrayList<>();
		final StringBuilder queryString = new StringBuilder();
		queryString.append(SqlQueries.CLINICS_FOR_SUPERUSER_MAIN_1);

		String state = (String) params.remove(Constants.PARAM_STATE);

		if (state == null || state.equals(Constants.ALL)) {
			queryString.append(SqlQueries.CLINICS_FOR_SUPERUSER_STATE_NO_CONDITION_2);
		} else {
			queryString.append(SqlQueries.CLINICS_FOR_SUPERUSER_STATE_CONDITION_EQUALS_2);
		}
		Long speciality_id = (Long) params.remove(Constants.PARAM_SPECIALITY_ID);

		if (speciality_id != null) {
			queryString.append(SqlQueries.CLINICS_FOR_SUPERUSER_SPECIALITY_CONDITION_3);
		}
		Integer pageSize = (Integer) params.remove(Constants.PARAM_PAGE_SIZE);
		Integer pageNumber = (Integer) params.remove(Constants.PARAM_PAGE_NUMBER);
		String order = (String) params.remove(Constants.PARAM_ORDER_BY);
		String endDate = (String) params.remove(Constants.PARAM_END);
		String beginningDate = (String) params.remove(Constants.PARAM_BEGINNING);

		queryString.append(GenericDaoImpl.getQueryParams(params, SqlQueries.ALIAS_CSP, SqlQueries.WHERE));

		if (beginningDate != null && endDate != null) {
			if (!params.isEmpty()) {
				queryString.append(" and changed between :begbjectinning and :end");
			} else {
				queryString.append(" where changed between :beginning and :end");
			}
		}


		if (order.equals("name")) {
			queryString.append(" order by commercial_name asc");
		}

		Query query = em.createNativeQuery(queryString.toString(), ClinicSuperuser.class);

		for (String parameterName : params.keySet()) {
			query.setParameter(parameterName, params.get(parameterName).toString());
		}

		if (speciality_id != null) {
			query.setParameter(Constants.PARAM_SPECIALITY_ID, speciality_id);
		}
		if (state == null || state.equals(Constants.ALL)) {
			query.setParameter(Constants.PARAM_STATE, StateType.DELETED.getName());
		} else {
			query.setParameter(Constants.PARAM_STATE, state);
		}
		if (beginningDate != null) {
			query.setParameter(Constants.PARAM_BEGINNING,
			        Date.from(LocalDate.parse(beginningDate).atStartOfDay(ZoneId.of("UTC"))
			                .toInstant()));
		}
		if (endDate != null) {
			query.setParameter(Constants.PARAM_END,
			        Date.from(LocalDate.parse(endDate).atStartOfDay(ZoneId.of("UTC")).toInstant()));
		}

		if (pageSize != null && pageNumber != null) {
			int startRow = pageSize * (pageNumber - 1);
			query.setFirstResult(startRow);
			query.setMaxResults(pageSize);
		}
		try {
			clinics = query.getResultList();
			logger.info("Found {} ClinicSuperuser returning", clinics.size());
		} catch (NoResultException e) {
			logger.warn("ClinicSuperuser with passed parameters not found");
		}
		return clinics;
	}

	@Override
	public long countForSuperuser(HashMap<String, Object> params) {
		logger.info("Counting Clinic Superuser");

		final StringBuilder queryString = new StringBuilder();
		queryString.append(SqlQueries.COUNT_CLINICS_FOR_SUPERUSER_MAIN_1);

		String state = (String) params.remove(Constants.PARAM_STATE);

		if (state == null || state.equals(Constants.ALL)) {
			queryString.append(SqlQueries.CLINICS_FOR_SUPERUSER_STATE_NO_CONDITION_2);
		} else {
			queryString.append(SqlQueries.CLINICS_FOR_SUPERUSER_STATE_CONDITION_EQUALS_2);
		}
		Long speciality_id = (Long) params.remove(Constants.PARAM_SPECIALITY_ID);

		if (speciality_id != null) {
			queryString.append(SqlQueries.CLINICS_FOR_SUPERUSER_SPECIALITY_CONDITION_3);
		}
		Integer pageSize = (Integer) params.remove(Constants.PARAM_PAGE_SIZE);
		Integer pageNumber = (Integer) params.remove(Constants.PARAM_PAGE_NUMBER);
		String order = (String) params.remove(Constants.PARAM_ORDER_BY);
		String endDate = (String) params.remove(Constants.PARAM_END);
		String beginningDate = (String) params.remove(Constants.PARAM_BEGINNING);

		queryString.append(GenericDaoImpl.getQueryParams(params, SqlQueries.ALIAS_CSP, SqlQueries.WHERE));

		if (beginningDate != null && endDate != null) {
			if (!params.isEmpty()) {
				queryString.append(" and changed between :beginning and :end");
			} else {
				queryString.append(" where changed between :beginning and :end");
			}
		}

		Query query = em.createNativeQuery(queryString.toString());

		for (String parameterName : params.keySet()) {
			query.setParameter(parameterName, params.get(parameterName).toString());
		}

		if (speciality_id != null) {
			query.setParameter(Constants.PARAM_SPECIALITY_ID, speciality_id);
		}

		if (state == null || state.equals(Constants.ALL)) {
			query.setParameter(Constants.PARAM_STATE, StateType.DELETED.getName());
		} else {
			query.setParameter(Constants.PARAM_STATE, state);
		}
		if (beginningDate != null) {
			query.setParameter(Constants.PARAM_BEGINNING,
			        Date.from(LocalDate.parse(beginningDate).atStartOfDay(ZoneId.of("UTC"))
			                .toInstant()));
		}
		if (endDate != null) {
			query.setParameter(Constants.PARAM_END,
			        Date.from(LocalDate.parse(endDate).atStartOfDay(ZoneId.of("UTC")).toInstant()));
		}
		BigInteger count = null;
		try {
			count = (BigInteger) query.getSingleResult();
			logger.info("Found {} ClinicSuperuser returning", count.toString());
            return count.longValue();
		} catch (NoResultException e) {
			logger.warn("ClinicSuperuser with passed parameters not found");
			return 0;
		}

	}

	@Override
	public List<ClinicSuperuser> getByName(String input) {
		logger.info("Fetching clinics with name {}", input);
		final StringBuilder queryString = new StringBuilder();
		queryString.append(SqlQueries.CLINICS_FOR_SUPERUSER_MAIN_1);
		queryString.append(SqlQueries.CLINICS_FOR_SUPERUSER_STATE_NO_CONDITION_2);
		queryString.append(" where commercial_name like concat('%',:input,'%')");
		Query query = em.createNativeQuery(queryString.toString(), ClinicSuperuser.class);
		query.setParameter("input", input).setMaxResults(5);
		query.setParameter(Constants.PARAM_STATE, StateType.DELETED.getName());
		query.setMaxResults(5);
		List<ClinicSuperuser> clinics = new ArrayList<>();
		try {
			clinics = query.getResultList();
			logger.info("Returning {} clinics by name", clinics.size(), input);
		} catch (NoResultException e) {
			logger.info("No clinics found with name {}", input);
		}
		return clinics;
	}

    @Override
    public List<ClinicSearchResultShort> getForSearchByFilter(Map<String, Object> params, Integer pageSize,
                                                              Integer pageNumber, String orderBy) {
        final StringBuilder queryString = new StringBuilder(SqlQueries.CLINIC_SEARCH_BASE);

        Long region_id = (Long) params.get(Constants.PARAM_REGION_ID);
        Long speciality_id = (Long) params.get(Constants.PARAM_SPECIALITY_ID);

        if (region_id != null) {
            queryString.append(SqlQueries.CLINIC_SEARCH_JOIN_REGIONS);
        }

        if (speciality_id != null) {
            queryString.append(SqlQueries.CLINIC_SEARCH_JOIN_SPECIALITIES);
        }


        queryString.append(GenericDaoImpl.getQueryParams(params, "", SqlQueries.WHERE));

        if (orderBy.equals("reviewsNumber")) {
            queryString.append(Constants.ORDER_BY_REVIEWS);
        } else if (orderBy.equals("rating")) {
            queryString.append(Constants.ORDER_BY_RATING);
        }

        final Query query = this.em.createNativeQuery(queryString.toString(), ClinicSearchResultShort.class);

        for (String parameterName : params.keySet()) {
            query.setParameter(parameterName, params.get(parameterName));
        }

        if (pageSize != null && pageNumber != null) {
            int startRow = pageSize * (pageNumber - 1);
            query.setFirstResult(startRow);
            query.setMaxResults(pageSize);
        }

        List<ClinicSearchResultShort> clinics = new ArrayList<>();

        try {
            clinics = query.getResultList();
            logger.info("Found {} ClinicSearchResultShort returning", clinics.size());
        } catch (NoResultException e) {
            logger.warn("ClinicSearchResultShort with passed parameters not found");
        }
        return clinics;
    }

    @Override
    public long countForSearchByFilter(Map<String, Object> params) {
        final StringBuilder queryString = new StringBuilder(SqlQueries.CLINIC_SEARCH_COUNT_BASE);

        Long region_id = (Long) params.get(Constants.PARAM_REGION_ID);
        Long speciality_id = (Long) params.get(Constants.PARAM_SPECIALITY_ID);

        if (region_id != null) {
            queryString.append(SqlQueries.CLINIC_SEARCH_JOIN_REGIONS);
        }

        if (speciality_id != null) {
            queryString.append(SqlQueries.CLINIC_SEARCH_JOIN_SPECIALITIES);
        }


        queryString.append(GenericDaoImpl.getQueryParams(params, "", SqlQueries.WHERE));

        final Query query = this.em.createNativeQuery(queryString.toString());

        for (String parameterName : params.keySet()) {
            query.setParameter(parameterName, params.get(parameterName));
        }

        BigInteger count = null;
        try {
            count = (BigInteger) query.getSingleResult();
            logger.info("Counted {} ClinicSearchResultShort", count.toString());
            return count.longValue();
        } catch (NoResultException e) {
            logger.warn("ClinicSearchResultShort with passed parameters not found");
            return 0;
        }
    }

    @Override
    public Clinic update(Clinic clinic) {
        return this.em.merge(clinic);
    }

    @Override
    public Object create(Object t) {
        this.em.persist(t);
        return t;
    }

}
