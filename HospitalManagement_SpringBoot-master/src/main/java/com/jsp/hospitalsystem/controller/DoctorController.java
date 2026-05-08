package com.jsp.hospitalsystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.hospitalsystem.dto.ResponseStructure;
import com.jsp.hospitalsystem.entity.Department;
import com.jsp.hospitalsystem.entity.Doctor;
import com.jsp.hospitalsystem.exception.IdNotFoundException;
import com.jsp.hospitalsystem.exception.NoRecordAvailableException;
import com.jsp.hospitalsystem.repository.DepartmentRepository;
import com.jsp.hospitalsystem.service.DoctorService;

@RestController
@RequestMapping("/doctor")
public class DoctorController {
	@Autowired
	DoctorService doctorService;
		
	@PostMapping
	public ResponseEntity<ResponseStructure<Doctor>> saveDoctor(@RequestBody Doctor doctor){
		return doctorService.saveDoctor(doctor);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Doctor>>> getAllDoctors(){
		return doctorService.getAllDoctors();
	}
	
	@GetMapping("/{doctorId}")
	public ResponseEntity<ResponseStructure<Doctor>> getDoctor(@PathVariable Integer doctorId){
		return doctorService.getDoctor(doctorId);
	}
	
	@GetMapping("/byspecialization/{specialization}")
	public ResponseEntity<ResponseStructure<List<Doctor>>> getDoctorBySpecialization(@PathVariable String specialization){
		return doctorService.getDoctorBySpecialization(specialization);
	}
	
	@GetMapping("/byavailableday/{availableDay}")
	public ResponseEntity<ResponseStructure<List<Doctor>>> getDoctorByAvailableDay(@PathVariable String availableDay){
		return doctorService.getDoctorByAvailableDay(availableDay);
	}
	
	@GetMapping("/bydepartment/{departmentName}")
	public ResponseEntity<ResponseStructure<List<Doctor>>> getDoctorByDepartment(@PathVariable String departmentName){
		return doctorService.getDoctorByDepartment(departmentName);
	}
	
	@GetMapping("/bypatient/{patientName}")
	public ResponseEntity<ResponseStructure<List<Doctor>>> getDoctorByPatient(@PathVariable String patientName){
		return doctorService.getDoctorByPatient(patientName);
	}
	
	@GetMapping("/byappointment/{appointmentId}")
	public ResponseEntity<ResponseStructure<Doctor>> getDoctorByAppointment(@PathVariable Integer appointmentId){
		return doctorService.getDoctorByAppointment(appointmentId);
	}
	
	@PutMapping
	public ResponseEntity<ResponseStructure<Doctor>> updateDoctor(@RequestBody Doctor doctor){
		return doctorService.updateDoctor(doctor);
	}
	
	@DeleteMapping("/{doctorId}")
	public ResponseEntity<ResponseStructure<String>> deleteDoctor(@PathVariable Integer doctorId){
		return doctorService.deleteDoctor(doctorId);
	}
	
	@GetMapping("/pagingandsorting/{pageNumber}/{pageSize}/{field}/{sortOrder}")
	public ResponseEntity<ResponseStructure<Page<Doctor>>> getDoctorByPagingAndSorting(@PathVariable int pageNumber, @PathVariable int pageSize, @PathVariable String field, @PathVariable String sortOrder){
		return doctorService.getDoctorByPagingAndSorting(pageNumber, pageSize, field, sortOrder);
	}
}
