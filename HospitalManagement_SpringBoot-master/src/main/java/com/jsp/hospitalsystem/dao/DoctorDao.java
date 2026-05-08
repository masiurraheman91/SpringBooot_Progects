package com.jsp.hospitalsystem.dao;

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
import com.jsp.hospitalsystem.exception.IdNotFoundException;
import com.jsp.hospitalsystem.exception.NoRecordAvailableException;
import com.jsp.hospitalsystem.repository.DepartmentRepository;
import com.jsp.hospitalsystem.repository.DoctorRepository;

@Repository
public class DoctorDao {
	@Autowired
	DoctorRepository doctorRepository;
	
	@Autowired
	DepartmentRepository departmentRepository;
	
	public Doctor saveDoctor(Doctor doctor) {
		 Integer deptId= doctor.getDepartment().getDepartmentId();

		    Department department = departmentRepository.findById(deptId)
		            .orElseThrow(() -> new NoRecordAvailableException("Department not found"));

		    doctor.setDepartment(department);
		return doctorRepository.save(doctor);
	}
	
	public List<Doctor> getAllDoctors(){
		List<Doctor> doctors=doctorRepository.findAll();
		if(doctors.isEmpty())
			throw new NoRecordAvailableException("DB is empty");
		else 
			return doctors;
	}
	
	public Doctor getDoctor(Integer doctorId) {
		return doctorRepository.findById(doctorId).orElseThrow(()->new IdNotFoundException("Id "+doctorId+" does not exist in DB"));	
	}
	
	public List<Doctor> getDoctorBySpecialization(String specialization){
		List<Doctor> doctors=doctorRepository.findBySpecialization(specialization);
		if(doctors.isEmpty())
			throw new IdNotFoundException("No doctor available with the respected specialization"+specialization);
		else
			return doctors;
	}
	
	public List<Doctor> getDoctorByAvailableDay(String availableDay){
		List<Doctor> doctors=doctorRepository.findByAvailableDaysContaining(availableDay);
		if(doctors.isEmpty())
			throw new IdNotFoundException("No doctor available in the respected day "+availableDay);
		else
			return doctors;
	}
	
	public List<Doctor> getDoctorByDepartment(String departmentName){
		List<Doctor> doctors=doctorRepository.findByDepartmentDepartmentName(departmentName);
		if(doctors.isEmpty())
			throw new IdNotFoundException("No doctor available in the respected department"+departmentName);
		else
			return doctors;
	}
		
	
	public Doctor updateDoctor(Doctor doctor) {
		if(doctor.getDoctorId()==null)
			throw new IdNotFoundException("Id must be passed");
		return doctorRepository.findById(doctor.getDoctorId()).orElseThrow(()->new IdNotFoundException("Id "+doctor.getDoctorId()+" does not exist in DB"));
	}
	
	public String deleteDoctor(Integer doctorId) {
		Optional<Doctor> opt = doctorRepository.findById(doctorId);
		if(opt.isPresent()) {
			doctorRepository.deleteById(doctorId);
			return "Record deleted";
		}
		else 
			throw new IdNotFoundException("Id "+doctorId+" does not exist in DB");
	}
	
	public List<Doctor> getDoctorByPatient(String patientName){
		List<Doctor> doctors=doctorRepository.findByAppointmentsPatientPatientName(patientName);
		if(doctors.isEmpty())
			throw new IdNotFoundException("No doctor available in the respected patient"+patientName);
		else
			return doctors;
	}
	
	public Doctor getDoctorByAppointment(Integer appointmentId) {
		return doctorRepository.findByAppointmentsAppointmentId(appointmentId).orElseThrow(()->new IdNotFoundException("Id "+appointmentId+" does not exist in DB"));
	}
	
	public Page<Doctor> getDoctorByPagingAndSorting(int pageNumber, int pageSize, String field, String onBasisOf){
		if(onBasisOf.equals("ascending")) {
			Page<Doctor> page=doctorRepository.findAll(PageRequest.of(pageNumber, pageSize, Sort.by(field).ascending()));
			if(page.isEmpty())
				throw new NoRecordAvailableException("DB is empty");
			else {
				return page;
			}
		}
		else {
			Page<Doctor> page=doctorRepository.findAll(PageRequest.of(pageNumber, pageSize, Sort.by(field).descending()));
			if(page.isEmpty())
				throw new NoRecordAvailableException("DB is empty");
			else {
				return page;
			}
		}	
	}
}
