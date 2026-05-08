package com.jsp.hospitalsystem.dao;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.jsp.hospitalsystem.entity.Appointment;
import com.jsp.hospitalsystem.entity.MedicalRecord;
import com.jsp.hospitalsystem.entity.Prescription;
import com.jsp.hospitalsystem.exception.AlreadyExistException;
import com.jsp.hospitalsystem.exception.IdNotFoundException;
import com.jsp.hospitalsystem.exception.NoRecordAvailableException;
import com.jsp.hospitalsystem.repository.MedicalRecordRepository;
import com.jsp.hospitalsystem.repository.PrescriptionRepository;

@Repository
public class PrescriptionDao {
	@Autowired
	PrescriptionRepository prescriptionRepository;
	
	@Autowired
	MedicalRecordRepository medicalRecordRepository;
	
	public Prescription savePrescription(Prescription prescription) {
		Integer recordId=prescription.getMedicalRecord().getRecordId();
	    MedicalRecord record = medicalRecordRepository.findById(recordId)
	            .orElseThrow(() -> new IdNotFoundException("No medical record exists for recordId " + recordId));

	    if (prescriptionRepository.existsByMedicalRecordRecordId(recordId)) {
	        throw new AlreadyExistException("Prescription already exists for medical record " + recordId);
	    }

	    prescription.setMedicalRecord(record);

	    return prescriptionRepository.save(prescription);
	}

	
	public List<Prescription> getAllPrescriptions(){
		List<Prescription> prescriptions=prescriptionRepository.findAll();
		if(prescriptions.isEmpty())
			throw new NoRecordAvailableException("DB is empty");
		else 
			return prescriptions;
	}
	
	public Prescription getPrescription(Integer prescriptionId) {
		return prescriptionRepository.findById(prescriptionId).orElseThrow(()->new IdNotFoundException("Id "+prescriptionId+" does not exist in DB"));	
	}
	
	public Prescription getPrescriptionByMedicalRecord(Integer recordId) {
		return prescriptionRepository.findByMedicalRecordRecordId(recordId).orElseThrow(()->new IdNotFoundException("Id "+recordId+" does not exist in DB"));	
	}
	
	public List<Prescription> getPrescriptionsByPatient(Integer patientId) {
		List<Prescription> prescriptions = prescriptionRepository.findByMedicalRecordPatientPatientId(patientId);
		if(prescriptions.isEmpty())
			throw new NoRecordAvailableException("No record available for the id "+patientId);
		return prescriptions;
	}
	
	public Page<Prescription> getPrescriptionByPagingAndSorting(int pageNumber, int pageSize, String field, String onBasisOf){
		if(onBasisOf.equals("ascending")) {
			Page<Prescription> page=prescriptionRepository.findAll(PageRequest.of(pageNumber, pageSize, Sort.by(field).ascending()));
			if(page.isEmpty())
				throw new NoRecordAvailableException("DB is empty");
			else {
				return page;
			}
		}
		else {
			Page<Prescription> page=prescriptionRepository.findAll(PageRequest.of(pageNumber, pageSize, Sort.by(field).descending()));
			if(page.isEmpty())
				throw new NoRecordAvailableException("DB is empty");
			else {
				return page;
			}
		}	
	}
}
