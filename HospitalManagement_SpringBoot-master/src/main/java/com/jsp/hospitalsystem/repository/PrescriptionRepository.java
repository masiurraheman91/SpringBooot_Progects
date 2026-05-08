package com.jsp.hospitalsystem.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.hospitalsystem.entity.Prescription;

public interface PrescriptionRepository extends JpaRepository<Prescription, Integer>{
	
	Boolean existsByMedicalRecordRecordId(Integer recordId);
	Optional<Prescription> findByMedicalRecordRecordId(Integer recordId);
	List<Prescription> findByMedicalRecordPatientPatientId(Integer patientId);
}
