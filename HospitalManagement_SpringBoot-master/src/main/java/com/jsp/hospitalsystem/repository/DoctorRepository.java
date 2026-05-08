package com.jsp.hospitalsystem.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.hospitalsystem.entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Integer>{
	List<Doctor> findBySpecialization(String specialization);
	List<Doctor> findByAvailableDaysContaining(String availableDays);
	List<Doctor> findByDepartmentDepartmentName(String departmentName);
	List<Doctor> findByAppointmentsPatientPatientName(String patientName);
	Optional<Doctor> findByAppointmentsAppointmentId(Integer appointmentId);
}
