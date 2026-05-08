package com.jsp.hospitalsystem.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.jsp.hospitalsystem.dao.MedicalRecordDao;
import com.jsp.hospitalsystem.dto.ResponseStructure;
import com.jsp.hospitalsystem.entity.Doctor;
import com.jsp.hospitalsystem.entity.MedicalRecord;

@Service
public class MedicalRecordService {
	
	@Autowired
	MedicalRecordDao medicalRecordDao;
	
	public ResponseEntity<ResponseStructure<MedicalRecord>> saveMedicalRecord(MedicalRecord medicalRecord, Integer appointmentId){
		ResponseStructure<MedicalRecord> res=new ResponseStructure<MedicalRecord>();
		res.setStatusCode(HttpStatus.CREATED.value());
		res.setMessage("Medical record inserted");
		res.setData(medicalRecordDao.saveMedicalRecord(medicalRecord, appointmentId));
		return new ResponseEntity<ResponseStructure<MedicalRecord>>(res, HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> getAllMedicalRecords(){
		ResponseStructure<List<MedicalRecord>> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("All medical record fetched");
		res.setData(medicalRecordDao.getAllMedicalRecords());
		return new ResponseEntity<ResponseStructure<List<MedicalRecord>>>(res, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<MedicalRecord>> getMedicalRecord(Integer recordId){
		ResponseStructure<MedicalRecord> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Medical record fetched");
		res.setData(medicalRecordDao.getMedicalRecord(recordId));
		return new ResponseEntity<ResponseStructure<MedicalRecord>>(res, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> getMedicalRecordsByPatient(Integer patientId){
		ResponseStructure<List<MedicalRecord>> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("All Medical record fetched");
		res.setData(medicalRecordDao.getMedicalRecordsByPatient(patientId));
		return new ResponseEntity<ResponseStructure<List<MedicalRecord>>>(res, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> getMedicalRecordsByDoctor(Integer doctorId){
		ResponseStructure<List<MedicalRecord>> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("All Medical record fetched");
		res.setData(medicalRecordDao.getMedicalRecordsByDoctor(doctorId));
		return new ResponseEntity<ResponseStructure<List<MedicalRecord>>>(res, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> getMedicalRecordsByVisitDate(LocalDate date){
		ResponseStructure<List<MedicalRecord>> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("All Medical record fetched");
		res.setData(medicalRecordDao.getMedicalRecordsByVisitDate(date));
		return new ResponseEntity<ResponseStructure<List<MedicalRecord>>>(res, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<MedicalRecord>> getMedicalRecordByAppointment(Integer appointmentId){
		ResponseStructure<MedicalRecord> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Medical record fetched");
		res.setData(medicalRecordDao.getMedicalRecordByAppointment(appointmentId));
		return new ResponseEntity<ResponseStructure<MedicalRecord>>(res, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Page<MedicalRecord>>> getMedicalRecordByPagingAndSorting(int pageNumber, int pageSize, String field, String onBasisOf){
		ResponseStructure<Page<MedicalRecord>> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("MedicalRecords with paging and sorting fetched");
		res.setData(medicalRecordDao.getMedicalRecordByPagingAndSorting(pageNumber, pageSize, field, onBasisOf));
		return new ResponseEntity<ResponseStructure<Page<MedicalRecord>>>(res, HttpStatus.OK);
	}
}
