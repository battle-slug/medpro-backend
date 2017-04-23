package com.demshin.medpro.dao;

import java.math.BigInteger;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.NonUniqueResultException;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.persistence.TemporalType;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.demshin.medpro.dto.ClinicDoctorReviewPair;
import com.demshin.medpro.entities.Review;
import com.demshin.medpro.util.Constants;
import com.demshin.medpro.util.SqlQueries;
import com.google.common.base.Strings;
@Repository
public class ReviewDaoImpl implements ReviewDao {
	private static final Logger logger = LoggerFactory.getLogger(ReviewDaoImpl.class);
	@PersistenceContext
	protected EntityManager em;

	private static DateFormat DATE_FORMAT_BEGINNING = new SimpleDateFormat("yyyy-MM-dd");
	private static DateFormat DATE_FORMAT_END = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	private static String END_OF_THE_DAY = "%s 23:59:59";

	@Override
	public Review save(Review review) {
		em.persist(review);
		em.flush();
		return review;
	}

	@Override
	public List<Review> getByDoctorId(Long id) {
		logger.info("Fetching reviews for doctor id {}", id);

		List<Review> reviews = new ArrayList<>();

		Query query = em.createNativeQuery(String.format(
		        "select review.* from review join doctorprofile on review.doctorprofile_id=doctorprofile.doctorprofile_id where doctorprofile.doctorBase_doctor_id=:doctor_id order by created desc limit %s",
		        Constants.LIMIT_REVIEWS_DOCTOR_OR_CLINIC_PAGE),
		        Review.class);
		query.setParameter("doctor_id", id);

		try {
			reviews = query.getResultList();
			logger.info("Found {} reviews for doctor id {}", reviews.size(), id);
		} catch (NoResultException e) {
			logger.warn("No reviews for doctor id {} found", id);
		}
		return reviews;
	}

	@Override
	public List<Review> getByDoctorProfileId(Long id) {
		logger.info("Getting List of reviews for doctorProfile_id {}", id);
		List<Review> reviews = new LinkedList<Review>();
		Query query = em.createNativeQuery(
		        "select review.* from review where doctorprofile_id=:doctorProfile_id",
		        Review.class);
		query.setParameter("doctorProfile_id", id);
		try {
			reviews = query.getResultList();
		} catch (NoResultException e) {
			logger.warn("Doctor with id {} doesn't have reviews", id);
		}
		return reviews;
	}

	@Override
	public List<Review> getByClinicId(Long id) {

		logger.info("Fetching reviews for clinic id {}", id);

		List<Review> reviews = new ArrayList<>();

		Query query = em.createNativeQuery(
		        String.format(
		                "select review.* from review where clinic_id=:clinic_id order by created desc limit %s",
		                Constants.LIMIT_REVIEWS_DOCTOR_OR_CLINIC_PAGE),
		        Review.class);
		query.setParameter("clinic_id", id);
		try {
			reviews = query.getResultList();
			logger.info("Returning {} reviews for clinic with id {}", reviews.size(), id);
		} catch (NoResultException e) {
			logger.info("Clinic with id {} doesn't have reviews", id);
		}
		return reviews;
	}

	@Override
	public List<ClinicDoctorReviewPair> getByFilter(Long clinicId, Long doctorProfileId, String startDate,
													String endDate, String orderBy, Integer pageNumber, Integer pageSize) {
		logger.info(
		        "Fetching reviews pairs for filter: clinicId {}, doctorProfileId {}, startDate: {}, endDate: {}", clinicId,
		        doctorProfileId, startDate, endDate);

		Map<Long, ClinicDoctorReviewPair> reviewsPairs = new LinkedHashMap<>();
		List<Review> reviews = new ArrayList<>();
		StringBuilder queryString = buildRequestForFilter(doctorProfileId, startDate, endDate);
		
		if ("date".equals(orderBy)) {
			queryString.append(SqlQueries.CLINIC_ADMIN_ORDER_BY_CREATED_CLAUSE_DESC);
		} else if ("doctor".equals(orderBy)) {
			queryString.append(SqlQueries.CLINIC_ADMIN_ORDER_BY_DOCTOR_NAME_CLAUSE_ASC);
		}

		Query query = em.createNativeQuery(
				queryString.toString(),
		        Review.class);

        query.setParameter("clinicId", clinicId);

		if (doctorProfileId != null && doctorProfileId > -1) {
			query.setParameter("doctorProfileId", doctorProfileId);
		}

		if (!Strings.isNullOrEmpty(startDate) && !Constants.ALL.equals(startDate)) {
			Calendar cal = Calendar.getInstance();
			try {
				cal.setTime(DATE_FORMAT_BEGINNING.parse(startDate));
			} catch (ParseException e) {
				logger.error("Start date {} for filter cannot be parsed.", startDate);
				e.printStackTrace();
			}
			query.setParameter("startDate", cal, TemporalType.DATE);
		}

		if (!Strings.isNullOrEmpty(endDate) && !Constants.ALL.equals(endDate)) {
			Calendar cal = Calendar.getInstance();

			try {
				cal.setTime(DATE_FORMAT_END.parse(String.format(END_OF_THE_DAY, endDate)));
			} catch (ParseException e) {
				logger.error("End date {} for filter cannot be parsed.", endDate);
				e.printStackTrace();
			}
			query.setParameter("endDate", cal, TemporalType.TIMESTAMP);
		}

		if (pageSize != null && pageNumber != null) {
			// We multiply by 2 because we actually fetching 2x rows: 1 for
			// clinic and 1 for doctor.
			int startRow = 2 * pageSize * (pageNumber - 1);
			query.setFirstResult(startRow);
			query.setMaxResults(pageSize * 2);
		}

		try {
			reviews = query.getResultList();
			for (Review review : reviews) {
				ClinicDoctorReviewPair pair = reviewsPairs.get(review.getId());
				if (pair == null) {
					pair = new ClinicDoctorReviewPair();
					pair.setId(review.getId());
					if (review.getClinicId() != null) {
						pair.setClinicReview(review);
						reviewsPairs.put(review.getId(), pair);
					} else {
						pair.setDoctorReview(review);
						reviewsPairs.put(review.getId(), pair);
					}
				} else {
					if (review.getClinicId() != null) {
						pair.setClinicReview(review);
					} else {
						pair.setDoctorReview(review);
					}
				}
			}

			logger.info(
			        "Returning {} reviews for filter: doctorProfileId {}, startDate: {}, endDate: {}",
			        reviews.size(), doctorProfileId, startDate, endDate);
		} catch (NoResultException e) {
			logger.info(
			        "No reviews found for filter: doctorProfileId {}, startDate: {}, endDate: {}",
			        doctorProfileId, startDate, endDate);
		}
		return new ArrayList(reviewsPairs.values());
	}

	@Override
	public long countForFilter(Long clinicId, Long doctorProfileId, String startDate, String endDate) {
		StringBuilder queryBuilder = new StringBuilder("select count(*) from (")
		        .append(buildRequestForFilter(doctorProfileId, startDate, endDate)).append(") lsr");
		Query query = em.createNativeQuery(queryBuilder.toString());

        query.setParameter("clinicId", clinicId);

		if (doctorProfileId != null && doctorProfileId > -1) {
			query.setParameter("doctorProfileId", doctorProfileId);
		}

		if (!Strings.isNullOrEmpty(startDate) && !Constants.ALL.equals(startDate)) {
			Calendar cal = Calendar.getInstance();
			try {
				cal.setTime(DATE_FORMAT_BEGINNING.parse(startDate));
			} catch (ParseException e) {
				logger.error("Start date {} for filter cannot be parsed.", startDate);
				e.printStackTrace();
			}
			query.setParameter("startDate", cal, TemporalType.DATE);
		}

		if (!Strings.isNullOrEmpty(endDate) && !Constants.ALL.equals(endDate)) {
			Calendar cal = Calendar.getInstance();
			try {
				cal.setTime(DATE_FORMAT_END.parse(String.format(END_OF_THE_DAY, endDate)));
			} catch (ParseException e) {
				logger.error("End date {} for filter cannot be parsed.", endDate);
				e.printStackTrace();
			}
			query.setParameter("endDate", cal, TemporalType.TIMESTAMP);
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

	private StringBuilder buildRequestForFilter(Long doctorProfileId, String startDate,
	        String endDate) {
		StringBuilder doctorQueryBuilder = new StringBuilder(
		        SqlQueries.CLINIC_ADMIN_DOCTOR_BASIC_REVIEW);
		StringBuilder clinicQueryBuilder = new StringBuilder(
		        SqlQueries.CLINIC_ADMIN_CLINIC_BASIC_REVIEW);

		boolean whereSet = false;

		if (doctorProfileId != null && doctorProfileId > -1) {
			// because doctorprofile's part already contains where clause for clinic id at the end.
			doctorQueryBuilder.append("and ")
			        .append(SqlQueries.CLINIC_ADMIN_REVIEW_DOCTORPROFILE_CLAUSE);
			clinicQueryBuilder.append("where ")
			        .append(SqlQueries.CLINIC_ADMIN_REVIEW_DOCTORPROFILE_CLAUSE);
			whereSet = true;
		}

		if (!Strings.isNullOrEmpty(startDate) && !Constants.ALL.equals(startDate)) {
			if (whereSet) {
				doctorQueryBuilder.append(" and ");
				clinicQueryBuilder.append(" and ");
			} else {
				doctorQueryBuilder.append("and ");
				clinicQueryBuilder.append("where ");
				whereSet = true;
			}
			doctorQueryBuilder.append(SqlQueries.CLINIC_ADMIN_START_DATE_CLAUSE);
			clinicQueryBuilder.append(SqlQueries.CLINIC_ADMIN_START_DATE_CLAUSE);
		}

		if (!Strings.isNullOrEmpty(endDate) && !Constants.ALL.equals(endDate)) {
			if (whereSet) {
				doctorQueryBuilder.append(" and ");
				clinicQueryBuilder.append(" and ");
			} else {
				doctorQueryBuilder.append("and ");
				clinicQueryBuilder.append("where ");
				whereSet = true;
			}
			doctorQueryBuilder.append(SqlQueries.CLINIC_ADMIN_END_DATE_CLAUSE);
			clinicQueryBuilder.append(SqlQueries.CLINIC_ADMIN_END_DATE_CLAUSE);
		}
		return doctorQueryBuilder.append(" union all ").append(clinicQueryBuilder);
	}

	@Override
	public List<Review> getByAppointmentId(Long id) {
		logger.info("Fetching reviews pairs for filter: appointmentId {}", id);
		List<Review> reviews = new ArrayList<>();

		Query query = em.createNativeQuery(SqlQueries.CLINIC_ADMIN_REVIEW_BY_APPOINTMENT_ID,
		        Review.class);
		query.setParameter("appointmentId", id);
		try {
			reviews = query.getResultList();
			logger.info("Returning {} reviews for appointment with id {}", reviews.size(), id);
		} catch (NoResultException e) {
			logger.info("Appointment with id {} doesn't have reviews", id);
		}
		return reviews;
	}

}
