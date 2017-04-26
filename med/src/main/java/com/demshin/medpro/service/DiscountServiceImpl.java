package com.demshin.medpro.service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.transaction.Transactional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demshin.medpro.dao.PromoDao;
import com.demshin.medpro.dto.Results;
import com.demshin.medpro.entities.Clinic;
import com.demshin.medpro.entities.Promo;
import com.demshin.medpro.entities.Speciality;
import com.demshin.medpro.entities.State;
import com.demshin.medpro.exception.IllegalDataException;
import com.demshin.medpro.util.Constants;
import com.demshin.medpro.util.ErrorMessages;
import com.demshin.medpro.util.StateType;
import com.demshin.medpro.validation.ValidationService;
import com.google.common.base.Strings;

@Service
@Transactional
public class DiscountServiceImpl implements DiscountService {

	private static final Logger logger = LoggerFactory.getLogger(DiscountServiceImpl.class);

	@Autowired
	PromoDao dao;

	@Autowired
	ClinicService clinicService;

	@Autowired
	NoHtmlSanitizer noHtmlSanitizer;

	@Autowired
	ValidationService validationService;
	
	@Autowired
	AWSUploadingService awsService;

	@Autowired
	StateService stateService;

	private List<String> validateFields(Promo promo) {
		logger.info("Validating Promo");
		List<String> errors = new ArrayList<>();
		errors.addAll(validationService.validateNotEmptyField(promo.getTitle(), "Title"));

		logger.info("Returning errors list size {} after validating Promo}", errors.size());
		return errors;
	}

	private List<String> sanitizeAllFields(Promo promo) {
		List<String> errors = new ArrayList<>();
		logger.info("Sanitizing Promo");
		int errorsCounter = 0;
		String text = Strings.nullToEmpty(promo.getText());
		if (!noHtmlSanitizer.sanitize(text).equals(text)) {
			errorsCounter++;
		}

		String title = Strings.nullToEmpty(promo.getTitle());
		if (!noHtmlSanitizer.sanitize(title).equals(title)) {
			errorsCounter++;
		}
		if (errorsCounter > 0) {
			errors.add(ErrorMessages.HTML_SANITIZING_ERROR);
		}
		logger.info("Returning errors list size {} after sanitizing Promo}", errors.size());
		return errors;
	}
	
	private String getSpecialitiesString(Set<Speciality> specialities) {
		StringBuilder result = new StringBuilder();
		for (Speciality speciality : specialities) {
			result.append(speciality.getSpecName());
			result.append(", ");
		}
		return result.delete(result.length() - 2, result.length()).toString();
	}

	@Override
	public Results getByClinicAndSpecialityAndRegion(String clinic, String speciality, String region, int pageSize, int pageNumber) {
		Long speciality_id = null;
		Long region_id = null;
		Long clinic_id = null;
		Results results = new Results();
		long count =0L;
		List<Promo> promos = null;
		if (clinic.matches("[0-9]+")) {
			clinic_id = Long.parseLong(clinic);
		}
		if (speciality.matches("[0-9]+")) {
			speciality_id = Long.parseLong(speciality);
		}
		if (region.matches("[0-9]+")) {
			region_id = Long.parseLong(region);
		}
		if (clinic_id != null) {
			promos = dao.getByClinicAndSpeciality(clinic_id, speciality_id);
		} else {
			promos = dao.getBySpecialityAndRegion(speciality_id, region_id, pageSize, pageNumber);
			count = dao.countBySpecialityAndRegion(speciality_id, region_id);
		}
		

		results.setResultList(promos);
		results.setCurrentPage(pageNumber);
		results.setTotalFound(count);
		results.setMaxPage((int) Math.ceil((count / (double) pageSize)));
		return results;
	}

	@Override
	public Map<String, Object> getByFilter(Long clinicId, Long specialityId, String beginning,
	        String end,
	        String state, String orderBy, Integer pageNumber) {
		Map<String, Object> results = new HashMap<>();
		List<Promo> promos = dao.getByFilter(clinicId, specialityId, beginning, end, state, orderBy,
		        pageNumber, Constants.PAGE_SIZE);

		long counter = dao.countByFilter(clinicId, specialityId, beginning, end, state);

		int maxPage = (int) Math.ceil((counter / (double) Constants.PAGE_SIZE));
		results.put("maxPage", maxPage);
		results.put("resultSet", promos);
		results.put("currentPage", pageNumber);
		return results;
	}

	@Override
	public Promo create(Promo promo, Long clinicId) throws IllegalDataException {
		if (promo == null || clinicId == null) {
			logger.info("Discount {} or clinicId is null, nothing to create.", promo, clinicId);
			throw new IllegalDataException("Wrong discount object");
		}
		if (promo.getId() != null) {
			logger.info("Discount with id {} already exists.", promo.getId());
			throw new IllegalDataException("Wrong discount object");
		}

		List<String> errors = new ArrayList<>();
		errors.addAll(sanitizeAllFields(promo));
		errors.addAll(validateFields(promo));

		if (promo.getSpecialities() == null || promo.getSpecialities().isEmpty()) {
			errors.add("Specialities cannot be empty.");
		}

		if (!errors.isEmpty()) {
			logger.info("Found {} errors while validating promo {}", errors.size());
			IllegalDataException e = new IllegalDataException();
			e.setCauses(errors);
			throw e;
		}
		String specialitiesInString = getSpecialitiesString(promo.getSpecialities());
		promo.setSpecialitiesInString(specialitiesInString);
		Clinic clinic = clinicService.get(clinicId);
		promo.setClinic(clinic);
		State state = stateService.getByType(StateType.ACTIVE.getName());
		promo.setState(state);

		if (promo.getImageBase64() != null && !promo.getImageBase64().isEmpty()) {
			String imageKey;
			String imageBase64 = promo.getImageBase64();
			try {
				imageKey = awsService.upload(imageBase64);
				promo.setImage(imageKey);
			} catch (IOException e) {
				logger.info("Error saving image {} for promo",
				        imageBase64.substring(0, Math.max(100, imageBase64.length())));
				errors.add("Error saving image for promo.");
				IllegalDataException ie = new IllegalDataException();
				ie.setCauses(errors);
				throw ie;
			}

		}

		return dao.create(promo);
	}

	@Override
	public Promo save(Promo promo, Long clinicId) throws IllegalDataException {
		if (promo == null || clinicId == null) {
			logger.info("Discount {} or clinicId is null, nothing to save.", promo, clinicId);
			throw new IllegalDataException("Wrong discount object");
		}
		if (promo.getId() == null) {
			logger.info("New discount, wrong method.", promo.getId());
			throw new IllegalDataException("Discount already exists");
		}
		Promo oldPromo = dao.get(promo.getId());
		if (oldPromo == null) {
			logger.info("Discount with id {} doesn't exist.", promo.getId());
			throw new IllegalDataException("Discount doesn't exist.");
		}

		if (!clinicId.equals(oldPromo.getClinic_id())) {
			logger.info(
			        "Discount with id {} created by clinic with id {} cannot be changed by clinic with id {} ",
			        promo.getId(), oldPromo.getClinic_id(), clinicId);
			throw new IllegalDataException("Discount doesn't exist.");
		}

		List<String> errors = new ArrayList<>();
		errors.addAll(sanitizeAllFields(promo));
		errors.addAll(validateFields(promo));
		
		if (promo.getSpecialities() == null || promo.getSpecialities().isEmpty()) {
			errors.add("Specialities cannot be empty.");
		}
		
		if (!errors.isEmpty()) {
			logger.info("Found {} errors while validating promo {}", errors.size(), promo.getId());
			IllegalDataException e = new IllegalDataException();
			e.setCauses(errors);
			throw e;
		}
		
		String specialitiesInString = getSpecialitiesString(promo.getSpecialities());
		
		oldPromo.setSpecialities(promo.getSpecialities());
		oldPromo.setSpecialitiesInString(specialitiesInString);
		oldPromo.setText(promo.getText());
		oldPromo.setTitle(promo.getTitle());
		oldPromo.setValidFrom(promo.getValidFrom());
		oldPromo.setValidTo(promo.getValidTo());
		
		if (promo.getImageBase64() != null && !promo.getImageBase64().isEmpty()) {
			String imageKey;
			String imageBase64 = promo.getImageBase64();
			try {
				imageKey = awsService.upload(imageBase64);
				oldPromo.setImage(imageKey);
			} catch (IOException e) {
				logger.info("Error saving image {} for promo",
				        imageBase64.substring(0, Math.max(100, imageBase64.length())));
				errors.add("Error saving image for promo.");
				IllegalDataException ie = new IllegalDataException();
				ie.setCauses(errors);
				throw ie;
			}

		}

		dao.edit(oldPromo);

		return oldPromo;
	}

	@Override
	public void delete(Long promoId, Long currentClinicId) throws IllegalDataException {
		if (promoId != null) {
			logger.info("Marking as deleted Promo with id {}", promoId);
			Promo promo = dao.get(promoId);
			if (promo == null) {
				logger.warn("Promo with id {} not found, nothing to mark as deleted", promoId);
				throw new IllegalDataException("Wrong discount.");
			} else {
				Long actualClinicId = promo.getClinic_id();
				if (!currentClinicId.equals(actualClinicId)) {
					logger.warn(
					        "Attempted deleting of promo {} by the wrong clinic with id {}, cancelling",
					        promoId, currentClinicId);
					throw new IllegalDataException("Wrong discount.");
				} else {
					State state = stateService.getByType(StateType.DELETED.getName());
					promo.setState(state);
					dao.edit(promo);
					logger.info("Marking as deleted Promo with id {} successful", promoId);
				}
			}
		} else {
			logger.warn("Promo profile_id is null, nothing to mark deleted");
			throw new IllegalDataException("Wrong discount.");
		}

	}

	@Override
	public Promo get(long id) {
		return dao.get(id);
	}

}
