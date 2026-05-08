package com.jsp.hospitalsystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.jsp.hospitalsystem.dao.PrescriptionDao;
import com.jsp.hospitalsystem.dto.ResponseStructure;
import com.jsp.hospitalsystem.entity.MedicalRecord;
import com.jsp.hospitalsystem.entity.Patient;
import com.jsp.hospitalsystem.entity.Prescription;
import com.jsp.hospitalsystem.exception.IdNotFoundException;
import com.jsp.hospitalsystem.exception.NoRecordAvailableException;

@Service
public class PrescriptionService {

	@Autowired
	PrescriptionDao prescriptionDao;
	
	public ResponseEntity<ResponseStructure<Prescription>> savePrescription(Prescription prescription){
		ResponseStructure<Prescription> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.CREATED.value());
		res.setMessage("Prescription record inserted");
		res.setData(prescriptionDao.savePrescription(prescription));
		return new ResponseEntity<ResponseStructure<Prescription>>(res, HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<List<Prescription>>> getAllPrescriptions(){
		ResponseStructure<List<Prescription>> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("All prescription record fetched");
		res.setData(prescriptionDao.getAllPrescriptions());
		return new ResponseEntity<ResponseStructure<List<Prescription>>>(res, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Prescription>> getPrescription(Integer prescriptionId){
		ResponseStructure<Prescription> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Prescription record fetched");
		res.setData(prescriptionDao.getPrescription(prescriptionId));
		return new ResponseEntity<ResponseStructure<Prescription>>(res, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Prescription>> getPrescriptionByMedicalRecord(Integer recordId){
		ResponseStructure<Prescription> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Prescription record fetched");
		res.setData(prescriptionDao.getPrescriptionByMedicalRecord(recordId));
		return new ResponseEntity<ResponseStructure<Prescription>>(res, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Prescription>>> getPrescriptionsByPatient(Integer patientId){
		ResponseStructure<List<Prescription>> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("All prescription record fetched");
		res.setData(prescriptionDao.getPrescriptionsByPatient(patientId));
		return new ResponseEntity<ResponseStructure<List<Prescription>>>(res, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Page<Prescription>>> getPrescriptionByPagingAndSorting(int pageNumber, int pageSize, String field, String onBasisOf){
		ResponseStructure<Page<Prescription>> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Prescriptions with paging and sorting fetched");
		res.setData(prescriptionDao.getPrescriptionByPagingAndSorting(pageNumber, pageSize, field, onBasisOf));
		return new ResponseEntity<ResponseStructure<Page<Prescription>>>(res, HttpStatus.OK);
	}

}
