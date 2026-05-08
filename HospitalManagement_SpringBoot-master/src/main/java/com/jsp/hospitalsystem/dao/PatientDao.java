package com.jsp.hospitalsystem.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.jsp.hospitalsystem.entity.Appointment;
import com.jsp.hospitalsystem.entity.Patient;
import com.jsp.hospitalsystem.exception.IdNotFoundException;
import com.jsp.hospitalsystem.exception.NoRecordAvailableException;
import com.jsp.hospitalsystem.repository.PatientRepository;

@Repository
public class PatientDao {
	@Autowired
	PatientRepository patientRepository;
	
	public Patient savePatient(Patient patient) {
		return patientRepository.save(patient);
	}
	
	public List<Patient> getAllPatients(){
		List<Patient> patients=patientRepository.findAll();
		if(patients.isEmpty())
			throw new NoRecordAvailableException("DB is empty");
		else 
			return patients;
	}
	
	public Patient getPatient(Integer patientId) {
		return patientRepository.findById(patientId).orElseThrow(()->new IdNotFoundException("Id "+patientId+" does not exist in DB"));	
	}
	
	public Patient getPatientByAppointment(Integer appointmentId) {
		return patientRepository.findByAppointmentsAppointmentId(appointmentId).orElseThrow(()->new IdNotFoundException("Id "+appointmentId+" does not exist in DB"));	
	}
	
	public Patient getPatientByMedicalRecord(Integer recordId) {
		return patientRepository.findByMedicalRecordsRecordId(recordId).orElseThrow(()->new IdNotFoundException("Id "+recordId+" does not exist in DB"));	
	}
	
	public List<Patient> getPatientByPhoneNumber(Long phoneNumber){
		List<Patient> patients=patientRepository.findByPhoneNumber(phoneNumber);
		if(patients.isEmpty())
			throw new NoRecordAvailableException("DB is empty");
		else 
			return patients;
	}
	
	public List<Patient> getPatientByAgeGreaterThan(Integer age){
		List<Patient> patients=patientRepository.findByAgeGreaterThan(age);
		if(patients.isEmpty())
			throw new NoRecordAvailableException("DB is empty");
		else 
			return patients;
	}
	
	public Patient updatePatient(Patient patient) {
		if(patient.getPatientId()==null)
			throw new IdNotFoundException("Id must be passed");
		return patientRepository.findById(patient.getPatientId()).orElseThrow(()->new IdNotFoundException("Id "+patient.getPatientId()+" does not exist in DB"));
	}
	
	public String deletePatient(Integer patientId) {
		Optional<Patient> opt = patientRepository.findById(patientId);
		if(opt.isPresent()) {
			patientRepository.deleteById(patientId);
			return "Record deleted";
		}
		else 
			throw new IdNotFoundException("Id "+patientId+" does not exist in DB");
	}
	
	public Page<Patient> getPatientByPagingAndSorting(int pageNumber, int pageSize, String field, String onBasisOf){
		if(onBasisOf.equals("ascending")) {
			Page<Patient> page=patientRepository.findAll(PageRequest.of(pageNumber, pageSize, Sort.by(field).ascending()));
			if(page.isEmpty())
				throw new NoRecordAvailableException("DB is empty");
			else {
				return page;
			}
		}
		else {
			Page<Patient> page=patientRepository.findAll(PageRequest.of(pageNumber, pageSize, Sort.by(field).descending()));
			if(page.isEmpty())
				throw new NoRecordAvailableException("DB is empty");
			else {
				return page;
			}
		}	
	}
}
