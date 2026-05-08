package com.jsp.hospitalsystem.dao;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.jsp.hospitalsystem.entity.Appointment;
import com.jsp.hospitalsystem.entity.Department;
import com.jsp.hospitalsystem.entity.Doctor;
import com.jsp.hospitalsystem.entity.Patient;
import com.jsp.hospitalsystem.enums.Status;
import com.jsp.hospitalsystem.exception.AlreadyExistException;
import com.jsp.hospitalsystem.exception.IdNotFoundException;
import com.jsp.hospitalsystem.exception.NoRecordAvailableException;
import com.jsp.hospitalsystem.repository.AppointmentRepository;
import com.jsp.hospitalsystem.repository.DoctorRepository;
import com.jsp.hospitalsystem.repository.PatientRepository;

@Repository
public class AppointmentDao {
	@Autowired
	AppointmentRepository appointmentRepository;
	@Autowired
	DoctorRepository doctorRepository;
	@Autowired
	PatientRepository patientRepository;
	
	public Appointment saveAppointment(Appointment appointment) {
		LocalDateTime d=appointment.getAppointmentDateTime();
		LocalDateTime start=d.toLocalDate().atStartOfDay();
		LocalDateTime end=d.toLocalDate().atTime(23, 59, 59);
		if(!(appointmentRepository.existsByDoctorDoctorIdAndAppointmentDateTime(appointment.getDoctor().getDoctorId(), d)) && !(appointmentRepository.existsByPatientPatientIdAndAppointmentDateTimeBetween(appointment.getPatient().getPatientId(), start, end))){
			Integer patientId=appointment.getPatient().getPatientId();
		    Patient patient=patientRepository.findById(patientId)
		            .orElseThrow(() -> new NoRecordAvailableException("Patient not found"));
		    Integer doctorId=appointment.getDoctor().getDoctorId();
		    Doctor doctor=doctorRepository.findById(doctorId).orElseThrow(() -> new NoRecordAvailableException("Doctor not found"));
		    appointment.setDoctor(doctor);
		    appointment.setPatient(patient);
			return appointmentRepository.save(appointment);
		}
		else
			throw new AlreadyExistException("Already we have an appointment in DB");
	}
	
	public List<Appointment> getAllAppointments(){
		List<Appointment> appointments=appointmentRepository.findAll();
		if(appointments.isEmpty())
			throw new NoRecordAvailableException("DB is empty");
		else 
			return appointments;
	}
	
	public Appointment getAppointment(Integer appointmentId) {
		return appointmentRepository.findById(appointmentId).orElseThrow(()->new IdNotFoundException("Id "+appointmentId+" does not exist in DB"));	
	}
	
	public List<Appointment> getAppointmentByDoctor(String doctorName){
		List<Appointment> appointments=appointmentRepository.findByDoctorDoctorName(doctorName);
		if(appointments.isEmpty())
			throw new NoRecordAvailableException("DB is empty");
		else 
			return appointments;
	}
	
	public List<Appointment> getAppointmentByPatient(String patientName){
		List<Appointment> appointments=appointmentRepository.findByPatientPatientName(patientName);
		if(appointments.isEmpty())
			throw new NoRecordAvailableException("DB is empty");
		else 
			return appointments;
	}
	
	public List<Appointment> getAppointmentByStatus(Status status){
		List<Appointment> appointments=appointmentRepository.findByStatus(status);
		if(appointments.isEmpty())
			throw new NoRecordAvailableException("DB is empty");
		else 
			return appointments;
	}
	
	public Appointment updateAppointmentStatus(Appointment appointment) {
		if(appointment.getAppointmentId()==null)
			throw new IdNotFoundException("Id must be passed");
		 appointmentRepository.findById(appointment.getAppointmentId()).orElseThrow(()->new IdNotFoundException("Id "+appointment.getAppointmentId()+" does not exist in DB"));
		 return appointmentRepository.save(appointment);
	}
	
	public String cancelAppointment(Integer appointmentId) {
		Appointment appointment=appointmentRepository.findById(appointmentId).orElseThrow(()->new IdNotFoundException("Id "+appointmentId+" not exist in database"));
		if(appointment.getStatus()==Status.CANCELLED)
			return "Appointment already cancelled";
		appointment.setStatus(Status.CANCELLED);
		appointmentRepository.save(appointment);
		return "Appointment cancelled successfully";
	}
	
	public List<Appointment> getAppointmentByDate(LocalDate date){
		LocalDateTime start=date.atStartOfDay();
		LocalDateTime end=date.atTime(23, 59, 59);
		List<Appointment> appointments=appointmentRepository.findByAppointmentDateTimeBetween(start, end);
		if(appointments.isEmpty())
			throw new NoRecordAvailableException("DB is empty");
		else 
			return appointments;
	}
	
	public Page<Appointment> getAppointmentByPagingAndSorting(int pageNumber, int pageSize, String field, String onBasisOf){
		if(onBasisOf.equals("ascending")) {
			Page<Appointment> page=appointmentRepository.findAll(PageRequest.of(pageNumber, pageSize, Sort.by(field).ascending()));
			if(page.isEmpty())
				throw new NoRecordAvailableException("DB is empty");
			else {
				return page;
			}
		}
		else {
			Page<Appointment> page=appointmentRepository.findAll(PageRequest.of(pageNumber, pageSize, Sort.by(field).descending()));
			if(page.isEmpty())
				throw new NoRecordAvailableException("DB is empty");
			else {
				return page;
			}
		}	
	}
}
