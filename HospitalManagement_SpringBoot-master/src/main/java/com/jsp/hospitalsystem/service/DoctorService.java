package com.jsp.hospitalsystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.jsp.hospitalsystem.dao.DoctorDao;
import com.jsp.hospitalsystem.dto.ResponseStructure;
import com.jsp.hospitalsystem.entity.Department;
import com.jsp.hospitalsystem.entity.Doctor;

@Service
public class DoctorService {
	@Autowired
	DoctorDao doctorDao;
	
	public ResponseEntity<ResponseStructure<Doctor>> saveDoctor(Doctor doctor){
		ResponseStructure<Doctor> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.CREATED.value());
		res.setMessage("Doctor record inserted");
		res.setData(doctorDao.saveDoctor(doctor));
		return new ResponseEntity<ResponseStructure<Doctor>>(res, HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<List<Doctor>>> getAllDoctors(){
		ResponseStructure<List<Doctor>> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("All Doctor records fetched");
		res.setData(doctorDao.getAllDoctors());
		return new ResponseEntity<ResponseStructure<List<Doctor>>>(res, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Doctor>> getDoctor(Integer doctorId){
		ResponseStructure<Doctor> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Doctor record fetched");
		res.setData(doctorDao.getDoctor(doctorId));
		return new ResponseEntity<ResponseStructure<Doctor>>(res, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Doctor>>> getDoctorBySpecialization(String specialization){
		ResponseStructure<List<Doctor>> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("All Doctor records fetched with the specialization"+specialization);
		res.setData(doctorDao.getDoctorBySpecialization(specialization));
		return new ResponseEntity<ResponseStructure<List<Doctor>>>(res, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Doctor>>> getDoctorByAvailableDay(String availableDay){
		ResponseStructure<List<Doctor>> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("All Doctor records fetched that the available on "+availableDay);
		res.setData(doctorDao.getDoctorByAvailableDay(availableDay));
		return new ResponseEntity<ResponseStructure<List<Doctor>>>(res, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Doctor>>> getDoctorByDepartment(String departmentName){
		ResponseStructure<List<Doctor>> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("All Doctor records fetched in the department "+departmentName);
		res.setData(doctorDao.getDoctorByDepartment(departmentName));
		return new ResponseEntity<ResponseStructure<List<Doctor>>>(res, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Doctor>> updateDoctor(Doctor doctor){
		ResponseStructure<Doctor> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.CREATED.value());
		res.setMessage("Department record updated");
		res.setData(doctorDao.updateDoctor(doctor));
		return new ResponseEntity<ResponseStructure<Doctor>>(res, HttpStatus.CREATED);

	}
	
	public ResponseEntity<ResponseStructure<String>> deleteDoctor(Integer doctorId){
		ResponseStructure<String> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Success");
		res.setData(doctorDao.deleteDoctor(doctorId));
		return new ResponseEntity<ResponseStructure<String>>(res, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Doctor>>> getDoctorByPatient(String patientName){
		ResponseStructure<List<Doctor>> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("All Doctor records fetched in the patient "+patientName);
		res.setData(doctorDao.getDoctorByPatient(patientName));
		return new ResponseEntity<ResponseStructure<List<Doctor>>>(res, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Doctor>> getDoctorByAppointment(Integer appointmentId){
		ResponseStructure<Doctor> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Department record updated");
		res.setData(doctorDao.getDoctorByAppointment(appointmentId));
		return new ResponseEntity<ResponseStructure<Doctor>>(res, HttpStatus.OK);

	}
	
	public ResponseEntity<ResponseStructure<Page<Doctor>>> getDoctorByPagingAndSorting(int pageNumber, int pageSize, String field, String onBasisOf){
		ResponseStructure<Page<Doctor>> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Doctors with paging and sorting fetched");
		res.setData(doctorDao.getDoctorByPagingAndSorting(pageNumber, pageSize, field, onBasisOf));
		return new ResponseEntity<ResponseStructure<Page<Doctor>>>(res, HttpStatus.OK);
	}
}
