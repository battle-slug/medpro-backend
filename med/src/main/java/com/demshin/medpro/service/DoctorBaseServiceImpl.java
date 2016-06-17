package com.demshin.medpro.service;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demshin.medpro.dao.DoctorBaseDao;
import com.demshin.medpro.entities.DoctorBase;
import com.demshin.medpro.exception.IllegalDataException;

@Service
@Transactional
public class DoctorBaseServiceImpl implements DoctorBaseService {

	@Autowired
	DoctorBaseDao dao;
	
	@Override
	public DoctorBase save(DoctorBase doctorBase) {
		try {
			doctorBase = dao.save(doctorBase);
		} catch (IllegalDataException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return doctorBase;
	}

	@Override
	public DoctorBase findById(Long doctorBase_id) {
		
		return dao.findById(doctorBase_id);
	}

}
