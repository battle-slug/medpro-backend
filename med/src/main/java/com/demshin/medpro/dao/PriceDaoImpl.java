//package com.demshin.medpro.dao;
//
//import java.util.List;
//import java.util.Map;
//
//import javax.persistence.TypedQuery;
//
//import org.springframework.stereotype.Repository;
//
//import com.demshin.medpro.entities.Price;
//
//@Repository
//public class PriceDaoImpl extends GenericDaoImpl<Price>implements PriceDao {
//
//	@Override
//	public List<Price> getListBySpecialityAndRegion(Map params, Long speciality_id, Long region_id, Integer pageSize,
//			Integer pageNumber, String order) {
//		final StringBuilder queryString = new StringBuilder(
////				"select distinct e from Price e left outer join fetch e.clinic left outer join fetch e.clinic.regions left outer join fetch e.doctor left outer join fetch e.doctor.specialities ds left outer join fetch e.doctor.clinics left outer join fetch e.doctor.regions dr");
//				"select distinct e from Price e left outer join fetch e.doctor join e.doctor.specialities ds join e.doctor.clinics dc join dc.regions dcr");
//		if (region_id != null && speciality_id != null) {
//			queryString.append(" where dcr.region_id=:region_id and ds.speciality_id=:speciality_id");
//			queryString.append(getQueryParamsJoin(params));
//		} else if (region_id != null && speciality_id == null) {
//			queryString.append(" where dcr.region_id=:region_id");
//			queryString.append(getQueryParamsJoin(params));
//		} else if (region_id == null && speciality_id != null) {
//			queryString.append(" where ds.speciality_id=:speciality_id");
//			queryString.append(getQueryParamsJoin(params));
//		} else {
//			queryString.append(getQueryParams(params));
//		}
//
//		if (order.equals("price")) {
//			queryString.append(" order by e.price asc");
//		} else if (order.equals("reviews")) {
//			queryString.append(" order by e.doctor.reviewsNumber desc");
//		} else if (order.equals("rating")) {
//			queryString.append(" order by e.doctor.rating desc");
//		}
//
//		TypedQuery<Price> query = em.createQuery(queryString.toString(), Price.class);
//		if (region_id != null && speciality_id != null) {
//			query.setParameter("region_id", region_id);
//			query.setParameter("speciality_id", speciality_id);
//		} else if (region_id != null && speciality_id == null) {
//			query.setParameter("region_id", region_id);
//		} else if (region_id == null && speciality_id != null) {
//			query.setParameter("speciality_id", speciality_id);
//		}
//
//		if (pageSize != null && pageNumber != null) {
//			int startRow = pageSize * (pageNumber - 1);
//			query.setFirstResult(startRow);
//			query.setMaxResults(pageSize);
//		}
//		return query.getResultList();
//	}
//
//	@Override
//	public List<Price> getByClinic(Long id) {
//		TypedQuery<Price> query = em.createQuery(
//				"select distinct e from Price e left outer join fetch e.clinic left outer join fetch e.doctor left outer join fetch e.doctor.specialities where e.clinic.clinic_id=:clinic_id order by e.price asc",
//				Price.class);
//		query.setParameter("clinic_id", id);
//
//		return query.getResultList();
//	}
//
//}
