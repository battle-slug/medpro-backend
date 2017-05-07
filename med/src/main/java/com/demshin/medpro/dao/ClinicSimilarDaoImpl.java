package com.demshin.medpro.dao;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.springframework.stereotype.Repository;

import com.demshin.medpro.entities.Clinic;
import com.demshin.medpro.entities.ClinicSimilar;
import com.demshin.medpro.util.Constants;

@Repository
public class ClinicSimilarDaoImpl implements ClinicSimilarDao {

	@PersistenceContext
	protected EntityManager em;

	@Override
	public List<ClinicSimilar> getAlike(Clinic clinic) {
		Map params = new HashMap<String, Object>();
		if (clinic.isNetwork()) {
			params.put("network", true);
		}
		params.put("not clinic.clinic_id", clinic.getClinic_id());
		Long speciality_id = clinic.getSpecialities().iterator().next().getSpeciality_id();
		Long region_id = clinic.getRegions().getRegion_id();
		params.put("speciality_id", speciality_id);
		params.put("region_id", region_id);
		final StringBuilder queryString = new StringBuilder("select clinic.clinic_id, clinic.commercial_name, clinic.image, clinic.rating, clinic.reviewsNumber, clinic.address, clinic.schedule from clinic join clinic_speciality on clinic.clinic_id=clinic_speciality.clinic_id join clinic_region on clinic.clinic_id=clinic_region.clinic_id");
		queryString.append(getQueryParams(params));
		Query query = em.createNativeQuery(queryString.toString(), ClinicSimilar.class);
		query.setMaxResults(Constants.SIMILARS_NUMBER);
		return query.getResultList();
	}

	private String getQueryParams(final Map<String, Object> params) {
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
