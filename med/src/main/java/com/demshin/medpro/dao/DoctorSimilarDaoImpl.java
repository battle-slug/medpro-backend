package com.demshin.medpro.dao;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;

import org.springframework.stereotype.Repository;

import com.demshin.medpro.entities.Doctor;
import com.demshin.medpro.entities.DoctorSimilar;

@Repository
public class DoctorSimilarDaoImpl implements DoctorSimilarDao {

	@PersistenceContext
	protected EntityManager em;
	
	
	@Override
	public List<DoctorSimilar> getAlike(Doctor doctor) {
		Map params = new HashMap<String, Object>();
		if (doctor.isKids()) {
			params.put("kids", true);
		}
		if (doctor.isHome()) {
			params.put("home", true);
		}
		params.put("not d.doctor_id", doctor.getDoctor_id());
		Long speciality_id = doctor.getSpecialities().iterator().next().getSpeciality_id();
		params.put("speciality_id", speciality_id);
		final StringBuilder queryString = new StringBuilder("select d from DoctorSimilar d");
		queryString.append(getQueryParams(params));
		TypedQuery<DoctorSimilar> query = em.createQuery(queryString.toString(), DoctorSimilar.class);
		query.setMaxResults(2);
		return query.getResultList();
	}
	
	protected String getQueryParams(final Map<String, Object> params) {
		final StringBuilder queryString = new StringBuilder();
		if ((params != null) && !params.isEmpty()) {
			queryString.append(" where ");
			for (final Iterator<Map.Entry<String, Object>> it = params.entrySet().iterator(); it.hasNext();) {
				final Map.Entry<String, Object> entry = it.next();
				if (entry.getValue() instanceof Boolean) {
					queryString.append(entry.getKey()).append(" is ").append(entry.getValue()).append(" ");
				} else {
					if (entry.getValue() instanceof Number) {
						if (entry.getKey().substring(0, 3).equals("not")) {
							queryString.append(entry.getKey().substring(4)).append(" <> ").append(entry.getValue());
						} else {
							queryString.append(entry.getKey()).append(" = ").append(entry.getValue());
						}
					} else {
						queryString.append(entry.getKey()).append(" = '").append(entry.getValue()).append("'");
					}
				}
				if (it.hasNext()) {
					queryString.append(" and ");
				}
			}
		}
		return queryString.toString();
	}

}
