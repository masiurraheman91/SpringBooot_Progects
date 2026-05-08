package com.jsp.hospitalsystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.jsp.hospitalsystem.dao.PatientDao;
import com.jsp.hospitalsystem.dto.ResponseStructure;
import com.jsp.hospitalsystem.entity.Doctor;
import com.jsp.hospitalsystem.entity.MedicalRecord;
import com.jsp.hospitalsystem.entity.Patient;

@Service
public class PatientService {

	@Autowired
	PatientDao patientDao;
	
	public ResponseEntity<ResponseStructure<Patient>> savePatient(Patient patient){
		ResponseStructure<Patient> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.CREATED.value());
		res.setMessage("Patient record inserted");
		res.setData(patientDao.savePatient(patient));
		return new ResponseEntity<ResponseStructure<Patient>>(res, HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<List<Patient>>> getAllPatients(){
		ResponseStructure<List<Patient>> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("All Patient records fetched");
		res.setData(patientDao.getAllPatients());
		return new ResponseEntity<ResponseStructure<List<Patient>>>(res, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Patient>> getPatient(Integer patientId){
		ResponseStructure<Patient> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Patient record fetched");
		res.setData(patientDao.getPatient(patientId));
		return new ResponseEntity<ResponseStructure<Patient>>(res, HttpStatus.OK);
	}
	
	
	public ResponseEntity<ResponseStructure<Patient>> getPatientByAppointment(Integer appointmentId){
		ResponseStructure<Patient> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Patient record fetched");
		res.setData(patientDao.getPatientByAppointment(appointmentId));
		return new ResponseEntity<ResponseStructure<Patient>>(res, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Patient>> getPatientByMedicalRecord(Integer recordId){
		ResponseStructure<Patient> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Patient record fetched");
		res.setData(patientDao.getPatientByMedicalRecord(recordId));
		return new ResponseEntity<ResponseStructure<Patient>>(res, HttpStatus.OK);
	}
	public ResponseEntity<ResponseStructure<List<Patient>>> getPatientByPhoneNumber(Long phoneNumber){
		ResponseStructure<List<Patient>> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("All Patient records fetched");
		res.setData(patientDao.getPatientByPhoneNumber(phoneNumber));
		return new ResponseEntity<ResponseStructure<List<Patient>>>(res, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Patient>>> getPatientByAgeGreaterThan(Integer age){
		ResponseStructure<List<Patient>> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("All Patient records fetched");
		res.setData(patientDao.getPatientByAgeGreaterThan(age));
		return new ResponseEntity<ResponseStructure<List<Patient>>>(res, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Patient>> updatePatient(Patient patient){
		ResponseStructure<Patient> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.CREATED.value());
		res.setMessage("Department record updated");
		res.setData(patientDao.updatePatient(patient));
		return new ResponseEntity<ResponseStructure<Patient>>(res, HttpStatus.CREATED);

	}
	
	public ResponseEntity<ResponseStructure<String>> deletePatient(Integer patientId){
		ResponseStructure<String> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Success");
		res.setData(patientDao.deletePatient(patientId));
		return new ResponseEntity<ResponseStructure<String>>(res, HttpStatus.OK);
	}
		
	public ResponseEntity<ResponseStructure<Page<Patient>>> getPatientByPagingAndSorting(int pageNumber, int pageSize, String field, String onBasisOf){
		ResponseStructure<Page<Patient>> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Patients with paging and sorting fetched");
		res.setData(patientDao.getPatientByPagingAndSorting(pageNumber, pageSize, field, onBasisOf));
		return new ResponseEntity<ResponseStructure<Page<Patient>>>(res, HttpStatus.OK);
	}
}
