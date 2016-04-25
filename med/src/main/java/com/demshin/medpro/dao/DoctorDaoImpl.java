package com.demshin.medpro.dao;

import java.math.BigInteger;
import java.util.List;
import java.util.Map;

import javax.persistence.Query;
import javax.persistence.TypedQuery;

import org.hibernate.Hibernate;
import org.springframework.stereotype.Repository;

import com.demshin.medpro.entities.Doctor;

@Repository
public class DoctorDaoImpl extends GenericDaoImpl<Doctor>implements DoctorDao {

	@Override
	public Object find(Object id) {
		System.out.println("Doctor find invoked");
		Doctor doctor = this.em.find(Doctor.class, id);
		Hibernate.initialize(doctor.getReviews());
		// Hibernate.initialize(doctor.getSchedules());

		return doctor;
	}

	@Override
	public long countBySpecialityAndRegion(Map params, Long speciality_id, Long region_id) {
		final StringBuilder queryString = new StringBuilder(
				"select count(*) from (select doctor.*, region.region_id, speciality.speciality_id from doctor join doctor_clinic on doctor.doctor_id=doctor_clinic.doctor_id join clinic on clinic.clinic_id=doctor_clinic.clinic_id join clinic_region on clinic.clinic_id=clinic_region.clinic_id join region on clinic_region.region_id=region.region_id join doctor_speciality on doctor.doctor_id=doctor_speciality.doctor_id join speciality on speciality.speciality_id=doctor_speciality.speciality_id");
		if (region_id != null && speciality_id != null) {
			queryString.append(" where region.region_id=:region_id and speciality.speciality_id=:speciality_id");
		} else if (region_id != null && speciality_id == null) {
			queryString.append(" where region.region_id=:region_id");
		} else if (region_id == null && speciality_id != null) {
			queryString.append(" where speciality.speciality_id=:speciality_id");
		}
		queryString.append(getQueryParamsJoin(params));
		queryString.append(" group by doctor_id");
		queryString.append(") as select2");
		final Query query = this.em.createNativeQuery(queryString.toString());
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
	public List<Doctor> getListBySpecialityAndRegion(Map params, Long speciality_id, Long region_id, Integer pageSize,
			Integer pageNumber, String order) {
		final StringBuilder queryString = new StringBuilder();

		if (region_id != null && speciality_id != null) {
			queryString.append(
					"select doctor_id, created, home, kids, courses, services, firstname, lastname, description, rating, reviewsnumber, image, startedworking, state_id, price from (select doctor.doctor_id, doctor.courses, doctor.created,doctor.home, doctor.kids, doctor.services, doctor.firstname,doctor.lastname,doctor.description,doctor.rating, doctor.reviewsnumber, doctor.image,doctor.startedworking, doctor.state_id, dpc.price, dpc.clinic_id, speciality.speciality_id from doctor  join doctor_speciality on doctor.doctor_id=doctor_speciality.doctor_id join speciality on doctor_speciality.speciality_id=speciality.speciality_id join doctor_clinic on doctor.doctor_id=doctor_clinic.doctor_id join clinic on doctor_clinic.clinic_id=clinic.clinic_id join price as dpc on dpc.doctor_id=doctor.doctor_id and dpc.clinic_id=clinic.clinic_id join (select clinic_id,doctor_id,min(price) price from (select price.price,price.price_id,price.clinic_id,price.doctor_id from price join clinic on price.clinic_id=clinic.clinic_id join clinic_region on clinic.clinic_id=clinic_region.clinic_id join region on region.region_id=clinic_region.region_id where region.region_id=:region_id) select3 group by doctor_id) as select2 where dpc.doctor_id=select2.doctor_id and dpc.clinic_id=select2.clinic_id and speciality.speciality_id=:speciality_id) as select3");
		} else if (region_id != null && speciality_id == null) {
			queryString.append(
					"select doctor_id, created, home, kids, courses, services, firstname, lastname, description, rating, reviewsnumber, image, startedworking, state_id, price from (select doctor.doctor_id, doctor.courses, doctor.created,doctor.home, doctor.kids, doctor.services, doctor.firstname,doctor.lastname,doctor.description,doctor.rating, doctor.reviewsnumber, doctor.image,doctor.startedworking, doctor.state_id, dpc.price, dpc.clinic_id, speciality.speciality_id from doctor  join doctor_speciality on doctor.doctor_id=doctor_speciality.doctor_id join speciality on doctor_speciality.speciality_id=speciality.speciality_id join doctor_clinic on doctor.doctor_id=doctor_clinic.doctor_id join clinic on doctor_clinic.clinic_id=clinic.clinic_id join price as dpc on dpc.doctor_id=doctor.doctor_id and dpc.clinic_id=clinic.clinic_id join (select clinic_id,doctor_id,min(price) price from (select price.price,price.price_id,price.clinic_id,price.doctor_id from price join clinic on price.clinic_id=clinic.clinic_id join clinic_region on clinic.clinic_id=clinic_region.clinic_id join region on region.region_id=clinic_region.region_id where region.region_id=:region_id) select3 group by doctor_id) as select2 where dpc.doctor_id=select2.doctor_id and dpc.clinic_id=select2.clinic_id) as select3");
		} else if (region_id == null && speciality_id != null) {
			queryString.append(
					"select doctor_id, created, home, kids, courses, services, firstname, lastname, description, rating, reviewsnumber, image, startedworking, state_id, price from (select doctor.doctor_id, doctor.courses, doctor.created,doctor.home, doctor.kids, doctor.services, doctor.firstname,doctor.lastname,doctor.description,doctor.rating, doctor.reviewsnumber, doctor.image,doctor.startedworking, doctor.state_id, dpc.price, dpc.clinic_id, speciality.speciality_id from doctor  join doctor_speciality on doctor.doctor_id=doctor_speciality.doctor_id join speciality on doctor_speciality.speciality_id=speciality.speciality_id join doctor_clinic on doctor.doctor_id=doctor_clinic.doctor_id join clinic on doctor_clinic.clinic_id=clinic.clinic_id join price as dpc on dpc.doctor_id=doctor.doctor_id and dpc.clinic_id=clinic.clinic_id join (select clinic_id,doctor_id,min(price) price from (select price.price,price.price_id,price.clinic_id,price.doctor_id from price join clinic on price.clinic_id=clinic.clinic_id join clinic_region on clinic.clinic_id=clinic_region.clinic_id join region on region.region_id=clinic_region.region_id) select3 group by doctor_id) as select2 where dpc.doctor_id=select2.doctor_id and dpc.clinic_id=select2.clinic_id and speciality.speciality_id=:speciality_id) as select3");
		} else {
			queryString.append(
					"select doctor_id, created, home, kids, courses, services, firstname, lastname, description, rating, state_id, reviewsnumber, image, startedworking, state_id, price from (select doctor.doctor_id, doctor.courses, doctor.created,doctor.home, doctor.kids, doctor.services, doctor.firstname,doctor.lastname,doctor.description,doctor.rating, doctor.reviewsnumber, doctor.image,doctor.startedworking, doctor.state_id, dpc.price, dpc.clinic_id, speciality.speciality_id from doctor  join doctor_speciality on doctor.doctor_id=doctor_speciality.doctor_id join speciality on doctor_speciality.speciality_id=speciality.speciality_id join doctor_clinic on doctor.doctor_id=doctor_clinic.doctor_id join clinic on doctor_clinic.clinic_id=clinic.clinic_id join price as dpc on dpc.doctor_id=doctor.doctor_id and dpc.clinic_id=clinic.clinic_id join (select clinic_id,doctor_id,min(price) price from (select price.price,price.price_id,price.clinic_id,price.doctor_id from price join clinic on price.clinic_id=clinic.clinic_id join clinic_region on clinic.clinic_id=clinic_region.clinic_id join region on region.region_id=clinic_region.region_id) select3 group by doctor_id) as select2 where dpc.doctor_id=select2.doctor_id and dpc.clinic_id=select2.clinic_id) as select3");
		}
		queryString.append(getQueryParams(params));
		queryString.append(" group by doctor_id");
		if (order.equals("price")) {
			queryString.append(" order by price asc");
		} else if (order.equals("reviews")) {
			queryString.append(" order by reviewsNumber desc");
		} else if (order.equals("rating")) {
			queryString.append(" order by rating desc");
		}

		Query query = em.createNativeQuery(queryString.toString(), Doctor.class);

		if (region_id != null && speciality_id != null) {
			query.setParameter("region_id", region_id);
			query.setParameter("speciality_id", speciality_id);
		} else if (region_id != null && speciality_id == null) {
			query.setParameter("region_id", region_id);
		} else if (region_id == null && speciality_id != null) {
			query.setParameter("speciality_id", speciality_id);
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
	public List<Doctor> getListByClinicAndSpeciality(Long clinic_id, Long speciality_id) {
		TypedQuery<Doctor> query = this.em.createQuery("select distinct d from Doctor d join d.specialities ds left outer join fetch d.clinics dc left outer join fetch d.specialities where dc.id.clinic_id=:clinic_id and ds.speciality_id=:speciality_id", Doctor.class);
		query.setParameter("clinic_id", clinic_id);
		query.setParameter("speciality_id", speciality_id);
		return query.getResultList();
	}

	@Override
	public List<Doctor> getListByClinic(Long clinic_id) {
		TypedQuery<Doctor> query = this.em.createQuery("select distinct d from Doctor d left outer join fetch d.clinics dc left outer join fetch d.specialities where dc.id.clinic_id=:clinic_id", Doctor.class);
		query.setParameter("clinic_id", clinic_id);
		return query.getResultList();
	}

	@Override
	public List<Doctor> getListBySpecialityRegionClinic(Map params, Long speciality_id, Long region_id,
			Integer pageSize, Integer pageNumber, String orderBy) {
		// TODO Auto-generated method stub
		return null;
	}

}
