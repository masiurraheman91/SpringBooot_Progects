package com.jsp.hospitalsystem.controller;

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
import com.jsp.hospitalsystem.entity.Prescription;
import com.jsp.hospitalsystem.service.PrescriptionService;

@RestController
@RequestMapping("/prescription")
public class PrescriptionController {
	
	@Autowired
	PrescriptionService prescriptionService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Prescription>> savePrescription(@RequestBody Prescription prescription){
		return prescriptionService.savePrescription(prescription);		
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Prescription>>> getAllPrescriptions(){
		return prescriptionService.getAllPrescriptions();
	}
	
	@GetMapping("/{prescriptionId}")
	public ResponseEntity<ResponseStructure<Prescription>> getPrescription(@PathVariable Integer prescriptionId){
		return prescriptionService.getPrescription(prescriptionId);
	}
	
	@GetMapping("/bymedicalrecord/{recordId}")
	public ResponseEntity<ResponseStructure<Prescription>> getPrescriptionByMedicalRecord(@PathVariable Integer recordId){
		return prescriptionService.getPrescriptionByMedicalRecord(recordId);
	}
	
	@GetMapping("/bypatient/{patientId}")
	public ResponseEntity<ResponseStructure<List<Prescription>>> getPrescriptionByPatient(@PathVariable Integer patientId){
		return prescriptionService.getPrescriptionsByPatient(patientId);
	}
	
	@GetMapping("/pagingandsorting/{pageNumber}/{pageSize}/{field}/{onBasisOf}")
	public ResponseEntity<ResponseStructure<Page<Prescription>>> getPrescriptionByPagingAndSorting(@PathVariable int pageNumber, @PathVariable int pageSize, @PathVariable String field, @PathVariable String onBasisOf){
		return prescriptionService.getPrescriptionByPagingAndSorting(pageNumber, pageSize, field, onBasisOf);
	}
}
