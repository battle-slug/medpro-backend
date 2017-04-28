package com.demshin.medpro.dao;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.persistence.Query;
import javax.persistence.TypedQuery;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.demshin.medpro.entities.Doctor;
import com.demshin.medpro.entities.DoctorName;
import com.demshin.medpro.util.Constants;
import com.demshin.medpro.util.SqlQueries;
import com.demshin.medpro.util.StateType;

@Repository
public class DoctorDaoImpl extends GenericDaoImpl<Doctor> implements DoctorDao {

    private static final Logger logger = LoggerFactory.getLogger(DoctorDaoImpl.class);

    @Override
    public Object find(Object id) {
        Query query = em.createNativeQuery(SqlQueries.DOCTOR_BY_ID, Doctor.class);
        query.setParameter("doctor_id", id);
        Doctor doctor = (Doctor) query.getResultList().get(0);
        return doctor;
    }

    // TODO That's enough doctorprofileId to fetch unique doctor.
    @Override
    public Doctor find(Long doctor_id, Long doctorprofile_id) {
        Query query = em.createNativeQuery(SqlQueries.DOCTOR_BY_ID_PROFILE_ID, Doctor.class);
        query.setParameter("doctor_id", doctor_id);
        query.setParameter("doctorprofile_id", doctorprofile_id);
        Doctor doctor = (Doctor) query.getSingleResult();

        return doctor;
    }

    @Override
    public long countBySpecialityAndRegion(Map<String, Object> params) {
        final StringBuilder queryString = new StringBuilder();
        queryString.append(SqlQueries.SELECT_COUNT_FROM);
        queryString.append(SqlQueries.DOCTORS_BY_REG_SPEC_MAIN);
        Long speciality_id = (Long) params.remove(Constants.PARAM_SPECIALITY_ID);
        if (speciality_id != null) {
            queryString.append(SqlQueries.DOCTORS_BY_REG_SPEC_ADD_SPEC_PART);
        }
        params.remove(Constants.PARAM_PAGE_SIZE);
        params.remove(Constants.PARAM_PAGE_NUMBER);
        params.remove(Constants.PARAM_ORDER_BY);

        queryString.append(SqlQueries.GROUP_BY_DPR);
        queryString.append(getQueryParams(params, SqlQueries.ALIAS_DPR, SqlQueries.HAVING));
        queryString.append(SqlQueries.SEL3_ALIAS_FOR_COUNT);
        Query query = em.createNativeQuery(queryString.toString());

        for (String parameterName : params.keySet()) {
            Object parameterValue = params.get(parameterName);
            if (parameterValue instanceof Boolean) {
                Boolean castedBoolean = (Boolean) parameterValue;
                query.setParameter(parameterName, castedBoolean);
            } else {
                query.setParameter(parameterName, parameterValue);
            }
        }

        if (speciality_id != null) {
            query.setParameter(Constants.PARAM_SPECIALITY_ID, speciality_id);
        }

        BigInteger count = (BigInteger) query.getSingleResult();
        return count.longValue();
    }

    @Override
    public List<Doctor> getListBySpecialityRegion(Map<String, Object> params) {
        final StringBuilder queryString = new StringBuilder();
        queryString.append(SqlQueries.DOCTORS_BY_REG_SPEC_MAIN);
        Long speciality_id = (Long) params.remove(Constants.PARAM_SPECIALITY_ID);
        if (speciality_id != null) {
            queryString.append(SqlQueries.DOCTORS_BY_REG_SPEC_ADD_SPEC_PART);
        }
        Integer pageSize = (Integer) params.remove(Constants.PARAM_PAGE_SIZE);
        Integer pageNumber = (Integer) params.remove(Constants.PARAM_PAGE_NUMBER);
        String order = (String) params.remove(Constants.PARAM_ORDER_BY);

        queryString.append(SqlQueries.GROUP_BY_DPR);
        queryString.append(getQueryParams(params, SqlQueries.ALIAS_DPR, SqlQueries.HAVING));
        if (order.equals("price")) {
            queryString.append(" order by price asc");
        } else if (order.equals("reviews")) {
            queryString.append(" order by doctor.reviewsNumber desc");
        } else if (order.equals("rating")) {
            queryString.append(" order by doctor.rating desc");
        }

        Query query = em.createNativeQuery(queryString.toString(), Doctor.class);

        for (String parameterName : params.keySet()) {
            Object parameterValue = params.get(parameterName);
            if (parameterValue instanceof Boolean) {
                Boolean castedBoolean = (Boolean) parameterValue;
                query.setParameter(parameterName, castedBoolean.toString());
            } else {
                query.setParameter(parameterName, parameterValue);
            }
        }

        if (speciality_id != null) {
            query.setParameter(Constants.PARAM_SPECIALITY_ID, speciality_id);
        }

        if (pageSize != null && pageNumber != null) {
            int startRow = pageSize * (pageNumber - 1);
            query.setFirstResult(startRow);
            query.setMaxResults(pageSize);
        }
        List<Doctor> doctors = query.getResultList();
        return doctors;
    }

    // @Override
    // public List<Doctor> getListBySpecialityAndRegion(Map params, Long
    // speciality_id, Long region_id, Integer pageSize,
    // Integer pageNumber, String order) {
    //
    // final StringBuilder queryString = new StringBuilder();
    // if (region_id != null && speciality_id != null) {
    // queryString.append(SqlQueries.DOCTORS_BY_REG_SPEC);
    // queryString.append(getQueryParams(params, SqlQueries.ALIAS_DPR,
    // SqlQueries.WHERE));
    // } else if (region_id != null && speciality_id == null) {
    // queryString.append(SqlQueries.DOCTORS_BY_REG);
    // queryString.append(getQueryParams(params, SqlQueries.ALIAS_DPR,
    // SqlQueries.WHERE));
    // } else if (region_id == null && speciality_id != null) {
    // queryString.append(SqlQueries.DOCTORS_BY_SPEC);
    // queryString.append(getQueryParams(params, SqlQueries.ALIAS_DOCTORPROFILE,
    // SqlQueries.WHERE));
    // } else {
    // queryString.append(SqlQueries.DOCTORS_ALL);
    // queryString.append(getQueryParams(params, SqlQueries.ALIAS_DOCTORPROFILE,
    // SqlQueries.WHERE));
    // }
    //
    // queryString.append("group by doctor_id");
    // if (order.equals("price")) {
    // queryString.append(" order by price asc");
    // } else if (order.equals("reviews")) {
    // queryString.append(" order by doctor.reviewsNumber desc");
    // } else if (order.equals("rating")) {
    // queryString.append(" order by doctor.rating desc");
    // }
    //
    // Query query = em.createNativeQuery(queryString.toString(), Doctor.class);
    //
    // if (region_id != null && speciality_id != null) {
    // query.setParameter("region_id", region_id);
    // query.setParameter("speciality_id", speciality_id);
    // } else if (region_id != null && speciality_id == null) {
    // query.setParameter("region_id", region_id);
    // } else if (region_id == null && speciality_id != null) {
    // query.setParameter("speciality_id", speciality_id);
    // }
    //
    // if (pageSize != null && pageNumber != null) {
    // int startRow = pageSize * (pageNumber - 1);
    // query.setFirstResult(startRow);
    // query.setMaxResults(pageSize);
    // }
    //
    // List<Doctor> doctors = query.getResultList();
    //
    // return doctors;
    // }

    @Override
    public List<Doctor> getListByClinicAndSpeciality(Long clinic_id, Long speciality_id) {
        Query query = em.createNativeQuery(SqlQueries.DOCTORS_BY_CLINIC_SPEC_SEARCH, Doctor.class);
        query.setParameter("clinic_id", clinic_id);
        query.setParameter("speciality_id", speciality_id);
        return query.getResultList();
    }

    @Override
    public List<Doctor> getListByClinic(Long clinic_id) {
        Query query = em.createNativeQuery(SqlQueries.DOCTORS_BY_CLINIC_SEARCH, Doctor.class);
        query.setParameter("clinic_id", clinic_id);
        return query.getResultList();
    }

    @Override
    public List<DoctorName> getNamesByInput(String input) {
        TypedQuery<DoctorName> query = em.createQuery(
                "select d from DoctorName d where d.label like concat('%', :input, '%')", DoctorName.class);
        query.setParameter("input", input);
        return query.getResultList();
    }

    @Override
    public List<DoctorName> getNamesByInput(String input, Long clinicId) {
        TypedQuery<DoctorName> query = em.createQuery(
                "select d from DoctorName d where d.label like concat('%', :input, '%')", DoctorName.class);
        query.setParameter("input", input);
        return query.getResultList();
    }

    @Override
    public List<Doctor> getListByClinic(Map<String, Object> params) {
        final StringBuilder queryString = new StringBuilder();
        Long clinic_id = (Long) params.get(Constants.PARAM_CLINIC_ID);

        if (clinic_id == null)
            return new ArrayList<Doctor>();
        queryString.append(SqlQueries.DOCTORS_BY_CLINIC_SEARCH_MAIN_1);
        String state = (String) params.remove(Constants.PARAM_STATE);
        if (state == null || state.equals(Constants.ALL)) {
            queryString.append(SqlQueries.DOCTORS_BY_CLINIC_SEARCH_STATE_NO_CONDITION_2);
        } else {
            queryString.append(SqlQueries.DOCTORS_BY_CLINIC_SEARCH_STATE_CONDITION_EQUALS_2);
        }
        Long speciality_id = (Long) params.remove(Constants.PARAM_SPECIALITY_ID);
        if (speciality_id != null) {
            queryString.append(SqlQueries.DOCTORS_BY_CLINIC_SEARCH_SPECIALITY_CONDITION_3);
        }
        Integer pageSize = (Integer) params.remove(Constants.PARAM_PAGE_SIZE);
        Integer pageNumber = (Integer) params.remove(Constants.PARAM_PAGE_NUMBER);
        String order = (String) params.remove(Constants.PARAM_ORDER_BY);

        queryString.append(getQueryParams(params, SqlQueries.ALIAS_DPR, SqlQueries.WHERE));

        if (order.equals("price")) {
            queryString.append(" order by price asc");
        } else if (order.equals("reviews")) {
            queryString.append(" order by doctor.reviewsNumber desc");
        } else if (order.equals("rating")) {
            queryString.append(" order by doctor.rating desc");
        } else if (order.equals("lastname")) {
            queryString.append(" order by lastname asc");
        } else if (order.equals("firstname")) {
            queryString.append(" order by firstname asc");
        }

        Query query = em.createNativeQuery(queryString.toString(), Doctor.class);

        for (String parameterName : params.keySet()) {
            Object parameterValue = params.get(parameterName);
            if (parameterValue instanceof Boolean) {
                Boolean castedBoolean = (Boolean) parameterValue;
                query.setParameter(parameterName, castedBoolean);
            } else {
                query.setParameter(parameterName, parameterValue);
            }
        }

        if (speciality_id != null) {
            query.setParameter(Constants.PARAM_SPECIALITY_ID, speciality_id);
        }

        if (state == null || state.equals(Constants.ALL)) {
            query.setParameter(Constants.PARAM_STATE, StateType.DELETED.getName());
        } else {
            query.setParameter(Constants.PARAM_STATE, state);
        }

        if (pageSize != null && pageNumber != null) {
            int startRow = pageSize * (pageNumber - 1);
            query.setFirstResult(startRow);
            query.setMaxResults(pageSize);
        }

        List<Doctor> doctors = query.getResultList();

        return doctors;
    }

    @Override
    public long countByClinic(Map<String, Object> params) {
        final StringBuilder queryString = new StringBuilder();
        Long clinicId = (Long) params.get(Constants.PARAM_CLINIC_ID);
        logger.info("Counting doctor profiles for clinic with id: {}", clinicId);
        if (clinicId == null) {
            logger.info("Clinic ID is null, returning 0");
            return 0;
        }
        queryString.append(SqlQueries.COUNT_DOCTORS_BY_CLINIC_SEARCH_MAIN_1);
        String state = (String) params.remove(Constants.PARAM_STATE);

        if (state == null || state.equals(Constants.ALL)) {
            queryString.append(SqlQueries.DOCTORS_BY_CLINIC_SEARCH_STATE_NO_CONDITION_2);
        } else {
            queryString.append(SqlQueries.DOCTORS_BY_CLINIC_SEARCH_STATE_CONDITION_EQUALS_2);
        }
        Long speciality_id = (Long) params.remove(Constants.PARAM_SPECIALITY_ID);

        if (speciality_id != null) {
            queryString.append(SqlQueries.DOCTORS_BY_CLINIC_SEARCH_SPECIALITY_CONDITION_3);
        }

        queryString.append(" where clinic_id=:" + Constants.PARAM_CLINIC_ID);

        Query query = em.createNativeQuery(queryString.toString());

        query.setParameter(Constants.PARAM_CLINIC_ID, clinicId);

        if (speciality_id != null) {
            query.setParameter(Constants.PARAM_SPECIALITY_ID, speciality_id);
        }

        if (state == null || state.equals(Constants.ALL)) {
            query.setParameter(Constants.PARAM_STATE, StateType.DELETED.getName());
        } else {
            query.setParameter(Constants.PARAM_STATE, state);
        }
        BigInteger count = (BigInteger) query.getSingleResult();
        logger.info("Found {} doctor profiles for clinic with id: {}", count.toString(), clinicId);
        return count.longValue();
    }

}
