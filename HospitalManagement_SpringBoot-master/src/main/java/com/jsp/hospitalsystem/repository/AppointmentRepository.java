package com.jsp.hospitalsystem.repository;


import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.hospitalsystem.entity.Appointment;
import com.jsp.hospitalsystem.entity.Doctor;
import com.jsp.hospitalsystem.entity.Patient;
import com.jsp.hospitalsystem.enums.Status;

public interface AppointmentRepository extends JpaRepository<Appointment, Integer>{
	
	Boolean existsByDoctorDoctorIdAndAppointmentDateTime(Integer doctorId, LocalDateTime appointmentDateTime);
	Boolean existsByPatientPatientIdAndAppointmentDateTimeBetween(Integer patientId, LocalDateTime start, LocalDateTime end);
	List<Appointment> findByDoctorDoctorName(String doctorName);
	List<Appointment> findByPatientPatientName(String patientName);
	List<Appointment> findByStatus(Status status);
	List<Appointment> findByAppointmentDateTimeBetween(LocalDateTime start, LocalDateTime end);
	Optional<Appointment> findByDoctorAndPatientAndAppointmentDateTime(Doctor doctor, Patient patient, LocalDateTime appointmentDateTime);
}
