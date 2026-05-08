package com.jsp.hospitalsystem.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.hospitalsystem.dto.ResponseStructure;
import com.jsp.hospitalsystem.entity.Doctor;
import com.jsp.hospitalsystem.entity.MedicalRecord;
import com.jsp.hospitalsystem.service.MedicalRecordService;

@RestController
@RequestMapping("/medicalrecord")
public class MedicalRecordController {
	@Autowired
	MedicalRecordService medicalRecordService;
	
	@PostMapping("/{appointmentId}")
	public ResponseEntity<ResponseStructure<MedicalRecord>> saveMedicalRecord(@RequestBody MedicalRecord medicalRecord, @PathVariable Integer appointmentId){
		return medicalRecordService.saveMedicalRecord(medicalRecord, appointmentId);		
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> getAllMedicalRecords(){
		return medicalRecordService.getAllMedicalRecords();
	}
	
	@GetMapping("/{recordId}")
	public ResponseEntity<ResponseStructure<MedicalRecord>> getMedicalRecord(@PathVariable Integer recordId){
		return medicalRecordService.getMedicalRecord(recordId);
	}
	
	@GetMapping("/bypatient/{patientId}")
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> getMedicalRecordByPatient(@PathVariable Integer patientId){
		return medicalRecordService.getMedicalRecordsByPatient(patientId);
	}
	
	@GetMapping("/bydoctor/{patientId}")
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> getMedicalRecordByDoctor(@PathVariable Integer doctorId){
		return medicalRecordService.getMedicalRecordsByDoctor(doctorId);
	}
	
	@GetMapping("/byvisitdate/{date}")
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> getMedicalRecordByPatient(@PathVariable LocalDate date){
		return medicalRecordService.getMedicalRecordsByVisitDate(date);
	}
	
	@GetMapping("/byappointment/{recordId}")
	public ResponseEntity<ResponseStructure<MedicalRecord>> getMedicalRecordByAppointment(@PathVariable Integer appointmentId){
		return medicalRecordService.getMedicalRecordByAppointment(appointmentId);
	}
	
	@GetMapping("/pagingandsorting/{pageNumber}/{pageSize}/{field}/{onBasisOf}")
	public ResponseEntity<ResponseStructure<Page<MedicalRecord>>> getMedicalRecordByPagingAndSorting(@PathVariable int pageNumber, @PathVariable int pageSize, @PathVariable String field, @PathVariable String onBasisOf){
		return medicalRecordService.getMedicalRecordByPagingAndSorting(pageNumber, pageSize, field, onBasisOf);
	}
}
