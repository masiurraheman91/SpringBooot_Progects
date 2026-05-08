package com.jsp.hospitalsystem.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.hospitalsystem.dto.ResponseStructure;
import com.jsp.hospitalsystem.entity.Appointment;
import com.jsp.hospitalsystem.enums.Status;
import com.jsp.hospitalsystem.service.AppointmentService;

@RestController
@RequestMapping("/appointment")
public class AppointmentController {
	@Autowired
	AppointmentService appointmentService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Appointment>> saveAppointment(@RequestBody Appointment appointment){
		return appointmentService.saveAppointment(appointment);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Appointment>>> getAllAppointments(){
		return appointmentService.getAllAppointments();
	}
	
	@GetMapping("/{appointmentId}")
	public ResponseEntity<ResponseStructure<Appointment>> getAppointment(@PathVariable Integer appointmentId){
		return appointmentService.getAppointment(appointmentId);
	}
	
	@GetMapping("/bydoctor/{doctorName}")
	public ResponseEntity<ResponseStructure<List<Appointment>>> getAppointmentByDoctor(@PathVariable String doctorName){
		return appointmentService.getAppointmentByDoctor(doctorName);
	}
	
	@GetMapping("/bypatient/{patientName}")
	public ResponseEntity<ResponseStructure<List<Appointment>>> getAppointmentByPatient(@PathVariable String patientName){
		return appointmentService.getAppointmentByPatient(patientName);
	}
	
	@GetMapping("/bystatus/{patientName}")
	public ResponseEntity<ResponseStructure<List<Appointment>>> getAppointmentByStatus(@PathVariable Status status){
		return appointmentService.getAppointmentByStatus(status);
	}
	
	@GetMapping("/bydate/{date}")
	public ResponseEntity<ResponseStructure<List<Appointment>>> getAppointmentByDate(@PathVariable LocalDate date){
		return appointmentService.getAppointmentByDate(date);
	}
	
	@PutMapping
	public ResponseEntity<ResponseStructure<Appointment>> updateAppointmentStatus(@RequestBody Appointment appointment){
		return appointmentService.updateAppointmentStatus(appointment);
	}
	
	@PutMapping("/appointmentId")
	public ResponseEntity<ResponseStructure<String>> cancelAppointmentStatus(@PathVariable Integer appointmentId){
		return appointmentService.cancelAppointment(appointmentId);
	}
	
	@GetMapping("/pagingandsorting/{pageNumber}/{pageSize}/{field}/{onBasisOf}")
	public ResponseEntity<ResponseStructure<Page<Appointment>>> getAppointmentByPagingAndSorting(@PathVariable int pageNumber, @PathVariable int pageSize, @PathVariable String field, @PathVariable String onBasisOf){
		return appointmentService.getAppointmentByPagingAndSorting(pageNumber, pageSize, field, onBasisOf);
	}
}
