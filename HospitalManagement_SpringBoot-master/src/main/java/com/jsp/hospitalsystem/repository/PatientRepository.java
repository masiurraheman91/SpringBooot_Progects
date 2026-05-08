package com.jsp.hospitalsystem.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.hospitalsystem.entity.Patient;

public interface PatientRepository extends JpaRepository<Patient, Integer>{
	List<Patient> findByPhoneNumber(Long phoneNumber);
	List<Patient> findByAgeGreaterThan(Integer age);
	Optional<Patient> findByAppointmentsAppointmentId(Integer appointmentId);
	Optional<Patient> findByMedicalRecordsRecordId(Integer recordId);
} 
