package com.jsp.hospitalsystem.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.hospitalsystem.entity.MedicalRecord;
import com.jsp.hospitalsystem.enums.Status;

public interface MedicalRecordRepository extends JpaRepository<MedicalRecord, Integer>{
	List<MedicalRecord> findByPatientPatientId(Integer patientId);
	Optional<MedicalRecord> findByPatientAppointmentsAppointmentId(Integer appointmentId);
	List<MedicalRecord> findByDoctorDoctorId(Integer doctorId);
	List<MedicalRecord> findByVisitDate(LocalDate date);
}
