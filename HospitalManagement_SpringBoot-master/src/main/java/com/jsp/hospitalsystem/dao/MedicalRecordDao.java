package com.jsp.hospitalsystem.dao;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.jsp.hospitalsystem.entity.Appointment;
import com.jsp.hospitalsystem.entity.Department;
import com.jsp.hospitalsystem.entity.Doctor;
import com.jsp.hospitalsystem.entity.MedicalRecord;
import com.jsp.hospitalsystem.entity.Patient;
import com.jsp.hospitalsystem.enums.Status;
import com.jsp.hospitalsystem.exception.IdNotFoundException;
import com.jsp.hospitalsystem.exception.NoRecordAvailableException;
import com.jsp.hospitalsystem.repository.AppointmentRepository;
import com.jsp.hospitalsystem.repository.DoctorRepository;
import com.jsp.hospitalsystem.repository.MedicalRecordRepository;
import com.jsp.hospitalsystem.repository.PatientRepository;

@Repository
public class MedicalRecordDao {
	
	@Autowired
	MedicalRecordRepository medicalRecordRepository;
	
	@Autowired
	AppointmentRepository appointmentRepository;
	@Autowired
	PatientRepository patientRepository;
	@Autowired
	DoctorRepository doctorRepository;
	
	
	public MedicalRecord saveMedicalRecord(MedicalRecord record, Integer appointmentId) {
	    Appointment appointment = appointmentRepository.findById(appointmentId).orElseThrow(() -> new NoRecordAvailableException("Appointment not found"));
	    if (appointment.getStatus() != Status.COMPLETED) {
	        throw new IdNotFoundException("Cannot create medical record before appointment is completed");
	    }
	    Integer doctorId=record.getDoctor().getDoctorId();
	    Doctor doctor = doctorRepository.findById(doctorId).orElseThrow(() -> new NoRecordAvailableException("Doctor not found"));
	    Integer patientId=record.getPatient().getPatientId();
	    Patient patient = patientRepository.findById(patientId).orElseThrow(() -> new NoRecordAvailableException("Patient not found"));
	    record.setDoctor(doctor);
	    record.setPatient(patient);
	    return medicalRecordRepository.save(record);
	}
	public List<MedicalRecord> getAllMedicalRecords(){
		List<MedicalRecord> medicalRecords=medicalRecordRepository.findAll();
		if(medicalRecords.isEmpty())
			throw new NoRecordAvailableException("DB is empty");
		else 
			return medicalRecords;
	}
	
	public MedicalRecord getMedicalRecord(Integer recordId) {
		return medicalRecordRepository.findById(recordId).orElseThrow(()->new IdNotFoundException("Id "+recordId+" does not exist in DB"));	
	}
	
	public List<MedicalRecord> getMedicalRecordsByPatient(Integer patientId) {
		List<MedicalRecord> medicalRecords = medicalRecordRepository.findByPatientPatientId(patientId);	
		if(medicalRecords.isEmpty())
			throw new NoRecordAvailableException("No record available for the id "+patientId);
		else
			return medicalRecords;
	}
	
	public List<MedicalRecord> getMedicalRecordsByDoctor(Integer doctorId) {
		List<MedicalRecord> medicalRecords = medicalRecordRepository.findByDoctorDoctorId(doctorId);	
		if(medicalRecords.isEmpty())
			throw new NoRecordAvailableException("No record available for the id "+doctorId);
		else
			return medicalRecords;
	}
	
	public List<MedicalRecord> getMedicalRecordsByVisitDate(LocalDate date) {
		List<MedicalRecord> medicalRecords = medicalRecordRepository.findByVisitDate(date);	
		if(medicalRecords.isEmpty())
			throw new NoRecordAvailableException("No record available for the date "+date);
		else
			return medicalRecords;
	}
	
	public MedicalRecord getMedicalRecordByAppointment(Integer appointmentId) {
		return medicalRecordRepository.findByPatientAppointmentsAppointmentId(appointmentId).orElseThrow(()->new IdNotFoundException("Id "+appointmentId+" does not exist in DB"));	
	}
	
	public Page<MedicalRecord> getMedicalRecordByPagingAndSorting(int pageNumber, int pageSize, String field, String onBasisOf){
		if(onBasisOf.equals("ascending")) {
			Page<MedicalRecord> page=medicalRecordRepository.findAll(PageRequest.of(pageNumber, pageSize, Sort.by(field).ascending()));
			if(page.isEmpty())
				throw new NoRecordAvailableException("DB is empty");
			else {
				return page;
			}
		}
		else {
			Page<MedicalRecord> page=medicalRecordRepository.findAll(PageRequest.of(pageNumber, pageSize, Sort.by(field).descending()));
			if(page.isEmpty())
				throw new NoRecordAvailableException("DB is empty");
			else {
				return page;
			}
		}	
	}
	
}
