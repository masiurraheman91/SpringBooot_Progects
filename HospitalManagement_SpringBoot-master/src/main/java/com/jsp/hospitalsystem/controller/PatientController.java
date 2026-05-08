package com.jsp.hospitalsystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.hospitalsystem.dto.ResponseStructure;
import com.jsp.hospitalsystem.entity.MedicalRecord;
import com.jsp.hospitalsystem.entity.Patient;
import com.jsp.hospitalsystem.service.PatientService;

@RestController
@RequestMapping("/patient")
public class PatientController {
	
	@Autowired
	PatientService patientService;

	@PostMapping
	public ResponseEntity<ResponseStructure<Patient>> savePatient(@RequestBody Patient patient){
		return patientService.savePatient(patient);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Patient>>> getAllPatients(){
		return patientService.getAllPatients();
	}
	
	@GetMapping("/{patientId}")
	public ResponseEntity<ResponseStructure<Patient>> getPatient(@PathVariable Integer patientId){
		return patientService.getPatient(patientId);
	}
	
	@GetMapping("/byphone/{phoneNumber}")
	public ResponseEntity<ResponseStructure<List<Patient>>> getPatientByPhoneNumber(@PathVariable Long phonenumber){
		return patientService.getPatientByPhoneNumber(phonenumber);
	}
	
	@GetMapping("/byage/{phoneNumber}")
	public ResponseEntity<ResponseStructure<List<Patient>>> getPatientByAgeGreaterThan(@PathVariable Integer age){
		return patientService.getPatientByAgeGreaterThan(age);
	}
	
	@GetMapping("/byappointment/{appointmentId}")
	public ResponseEntity<ResponseStructure<Patient>> getPatientByAppointment(@PathVariable Integer appointmentId){
		return patientService.getPatientByAppointment(appointmentId);
	}
	
	@GetMapping("/bymedicalrecord/{recordId}")
	public ResponseEntity<ResponseStructure<Patient>> getDoctor(@PathVariable Integer recordId){
		return patientService.getPatientByMedicalRecord(recordId);
	}
	@PutMapping
	public ResponseEntity<ResponseStructure<Patient>> updatePatient(@RequestBody Patient patient){
		return patientService.updatePatient(patient);
	}
	
	@DeleteMapping
	public ResponseEntity<ResponseStructure<String>> deleteDoctor(@PathVariable Integer patientId){
		return patientService.deletePatient(patientId);
	}
	
	@GetMapping("/pagingandsorting/{pageNumber}/{pageSize}/{field}/{onBasisOf}")
	public ResponseEntity<ResponseStructure<Page<Patient>>> getPatientByPagingAndSorting(@PathVariable int pageNumber, @PathVariable int pageSize, @PathVariable String field, @PathVariable String onBasisOf){
		return patientService.getPatientByPagingAndSorting(pageNumber, pageSize, field, onBasisOf);
	}
}
