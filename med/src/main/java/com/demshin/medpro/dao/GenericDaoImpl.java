package com.demshin.medpro.dao;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import com.demshin.medpro.util.Constants;
import com.demshin.medpro.util.SqlQueries;
import com.google.common.base.Strings;

public class GenericDaoImpl<T> implements GenericDao {

    @PersistenceContext
    protected EntityManager em;

    private Class<T> type;

    public GenericDaoImpl() {
        Type t = getClass().getGenericSuperclass();
        ParameterizedType pt = (ParameterizedType) t;
        type = (Class) pt.getActualTypeArguments()[0];
    }

    @Override
    public long count(Map params) {
        final StringBuilder queryString = new StringBuilder("SELECT count(d) from ");
        queryString.append(type.getSimpleName()).append(" d ");
        queryString.append(getQueryParams(params, "", SqlQueries.WHERE));
        final Query query = this.em.createQuery(queryString.toString());

        if (params.containsKey(Constants.PARAM_NETWORK)) {
            query.setParameter(Constants.PARAM_NETWORK, params.get(Constants.PARAM_NETWORK));
        }

        return (Long) query.getSingleResult();
    }

    @Override
    public long countBySpecialityAndRegion(Map params, Long speciality_id, Long region_id) {
        final StringBuilder queryString = new StringBuilder("SELECT count(d) from ");
        queryString.append(type.getSimpleName()).append(
                " d  join d.regions r join d.specialities s where r.region_id=:region_id and s.speciality_id=:speciality_id");
        queryString.append(getQueryParamsJoin(params));
        final Query query = this.em.createQuery(queryString.toString());

        if (params.containsKey(Constants.PARAM_NETWORK)) {
            query.setParameter(Constants.PARAM_NETWORK, params.get(Constants.PARAM_NETWORK));
        }

        query.setParameter("region_id", region_id);
        query.setParameter("speciality_id", speciality_id);
        return (Long) query.getSingleResult();
    }

    @Override
    public long countByRegion(Map params, Long region_id) {
        final StringBuilder queryString = new StringBuilder("SELECT count(d) from ");
        queryString.append(type.getSimpleName()).append(" d  join d.regions r where r.region_id=:region_id");
        queryString.append(getQueryParamsJoin(params));


        final Query query = this.em.createQuery(queryString.toString());

        if (params.containsKey(Constants.PARAM_NETWORK)) {
            query.setParameter(Constants.PARAM_NETWORK, params.get(Constants.PARAM_NETWORK));
        }

        query.setParameter("region_id", region_id);
        return (Long) query.getSingleResult();
    }

    @Override
    public long countBySpeciality(Map params, Long speciality_id) {
        final StringBuilder queryString = new StringBuilder("SELECT count(d) from ");
        queryString.append(type.getSimpleName())
                .append(" d  join d.specialities s where s.speciality_id=:speciality_id");
        queryString.append(getQueryParamsJoin(params));
        final Query query = this.em.createQuery(queryString.toString());

        if (params.containsKey(Constants.PARAM_NETWORK)) {
            query.setParameter(Constants.PARAM_NETWORK, params.get(Constants.PARAM_NETWORK));
        }

        query.setParameter("speciality_id", speciality_id);
        return (Long) query.getSingleResult();
    }

    @Override
    public List<T> getListBySpecialityAndRegion(Map params, Long speciality_id, Long region_id, Integer pageSize,
                                                Integer pageNumber, String orderBy) {
        final StringBuilder queryString = new StringBuilder("SELECT d from ");
        queryString.append(type.getSimpleName()).append(
                " d  join d.regions r join d.specialities s where r.region_id=:region_id and s.speciality_id=:speciality_id");
        queryString.append(getQueryParamsJoin(params));

        if (orderBy.equals("reviewsNumber")) {
            queryString.append(Constants.ORDER_BY_REVIEWS);
        } else if (orderBy.equals("rating")) {
            queryString.append(Constants.ORDER_BY_RATING);
        }
        final Query query = this.em.createQuery(queryString.toString());
        if (params.containsKey(Constants.PARAM_NETWORK)) {
            query.setParameter(Constants.PARAM_NETWORK, params.get(Constants.PARAM_NETWORK));
        }

        query.setParameter("region_id", region_id);
        query.setParameter("speciality_id", speciality_id);
        if (pageSize != null && pageNumber != null) {
            int startRow = pageSize * (pageNumber - 1);
            query.setFirstResult(startRow);
            query.setMaxResults(pageSize);
        }
        return (List<T>) query.getResultList();
    }

    @Override
    public List<T> getListBySpeciality(Map params, Long speciality_id, Integer pageSize, Integer pageNumber,
                                       String orderBy) {
        final StringBuilder queryString = new StringBuilder("SELECT d from ");
        queryString.append(type.getSimpleName())
                .append(" d  join d.specialities s where s.speciality_id=:speciality_id");
        queryString.append(getQueryParamsJoin(params));

        if (orderBy.equals("reviewsNumber")) {
            queryString.append(Constants.ORDER_BY_REVIEWS);
        } else if (orderBy.equals("rating")) {
            queryString.append(Constants.ORDER_BY_RATING);
        }
        final Query query = this.em.createQuery(queryString.toString());
        if (params.containsKey(Constants.PARAM_NETWORK)) {
            query.setParameter(Constants.PARAM_NETWORK, params.get(Constants.PARAM_NETWORK));
        }

        query.setParameter("speciality_id", speciality_id);
        if (pageSize != null && pageNumber != null) {
            int startRow = pageSize * (pageNumber - 1);
            query.setFirstResult(startRow);
            query.setMaxResults(pageSize);
        }
        return (List<T>) query.getResultList();
    }

    @Override
    public List<T> getListByRegion(Map params, Long region_id, Integer pageSize, Integer pageNumber, String orderBy) {
        final StringBuilder queryString = new StringBuilder("SELECT d from ");
        queryString.append(type.getSimpleName()).append(" d  join d.regions r where r.region_id=:region_id");
        queryString.append(getQueryParamsJoin(params));

        if (orderBy.equals("reviewsNumber")) {
            queryString.append(Constants.ORDER_BY_REVIEWS);
        } else if (orderBy.equals("rating")) {
            queryString.append(Constants.ORDER_BY_RATING);
        }

        final Query query = this.em.createQuery(queryString.toString());

        if (params.containsKey(Constants.PARAM_NETWORK)) {
            query.setParameter(Constants.PARAM_NETWORK, params.get(Constants.PARAM_NETWORK));
        }

        query.setParameter("region_id", region_id);
        if (pageSize != null && pageNumber != null) {
            int startRow = pageSize * (pageNumber - 1);
            query.setFirstResult(startRow);
            query.setMaxResults(pageSize);
        }
        return (List<T>) query.getResultList();
    }

    @Override
    public List<T> getList(Map params, Integer pageSize, Integer pageNumber, String orderBy) {
        final StringBuilder queryString = new StringBuilder("SELECT d from ");
        queryString.append(type.getSimpleName()).append(" d ");
        queryString.append(getQueryParams(params, "", SqlQueries.WHERE));
        if (orderBy.equals("reviewsNumber")) {
            queryString.append(Constants.ORDER_BY_REVIEWS);
        } else if (orderBy.equals("rating")) {
            queryString.append(Constants.ORDER_BY_RATING);
        }
        final Query query = this.em.createQuery(queryString.toString());
        if (params.containsKey(Constants.PARAM_NETWORK)) {
            query.setParameter(Constants.PARAM_NETWORK, params.get(Constants.PARAM_NETWORK));
        }

        if (pageSize != null && pageNumber != null) {
            int startRow = pageSize * (pageNumber - 1);
            query.setFirstResult(startRow);
            query.setMaxResults(pageSize);
        }
        return (List<T>) query.getResultList();
    }

    protected String getQueryParamsJoin(final Map<String, Object> params) {
        final StringBuilder queryString = new StringBuilder();
        if ((params != null) && !params.isEmpty()) {
            queryString.append(" and ");
            for (final Iterator<Map.Entry<String, Object>> it = params.entrySet().iterator(); it.hasNext(); ) {
                final Map.Entry<String, Object> entry = it.next();
                String fieldName = entry.getKey();
                if (entry.getValue() instanceof Boolean) {
                    queryString.append(fieldName).append(" = ").append(":").append(fieldName).append(" ");
                } else {
                    if (entry.getValue() instanceof Number) {
                        if (entry.getKey().substring(0, 3).equals("not")) {
                            queryString.append(fieldName.substring(4)).append(" <> ").append(":").append(fieldName.substring(4));
                        } else {
                            queryString.append(fieldName).append(" = ").append(":").append(fieldName);
                        }
                    } else {
                        queryString.append(fieldName).append(" = ").append(":").append(fieldName);
                    }
                }
                if (it.hasNext()) {
                    queryString.append(" and ");
                }
            }
        }
        return queryString.toString();
    }

    protected static String getQueryParams(final Map<String, Object> params, String alias,
                                           String clause) {
        final StringBuilder queryString = new StringBuilder();
        if ((params != null) && !params.isEmpty()) {
            queryString.append(clause);
            for (final Iterator<Map.Entry<String, Object>> it = params.entrySet().iterator(); it.hasNext(); ) {
                final Map.Entry<String, Object> entry = it.next();
                String fieldName = entry.getKey();
                if (entry.getValue() instanceof Boolean) {
                    queryString.append(alias).append(fieldName).append(" = ").append(":").append(fieldName).append(" ");
                } else {
                    if (entry.getValue() instanceof Number) {
                        queryString.append(alias).append(fieldName).append(" = ").append(":").append(fieldName);
                    } else {
                        queryString.append(alias).append(fieldName).append(" = ").append(":").append(fieldName);
                    }
                }
                if (it.hasNext()) {
                    queryString.append(" and ");
                }
            }
        }
        return queryString.toString();
    }

    @Override
    public Object create(Object t) {
        this.em.persist(t);
        return t;
    }

    @Override
    public Object find(Object id) {
        return (T) this.em.find(type, id);
    }

    @Override
    public void delete(Object id) {
        this.em.remove(this.em.getReference(type, id));
    }

    @Override
    public Object update(Object t) {
        return this.em.merge(t);
    }

}
