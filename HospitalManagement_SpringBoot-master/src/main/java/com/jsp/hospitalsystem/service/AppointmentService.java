package com.jsp.hospitalsystem.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.jsp.hospitalsystem.dao.AppointmentDao;
import com.jsp.hospitalsystem.dto.ResponseStructure;
import com.jsp.hospitalsystem.entity.Appointment;
import com.jsp.hospitalsystem.entity.Patient;
import com.jsp.hospitalsystem.enums.Status;

@Service
public class AppointmentService {
	
	@Autowired
	AppointmentDao appointmentDao;
	
	public ResponseEntity<ResponseStructure<Appointment>> saveAppointment(Appointment appointment){
		ResponseStructure<Appointment> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.CREATED.value());
		res.setMessage("Appointment record inserted");
		res.setData(appointmentDao.saveAppointment(appointment));
		return new ResponseEntity<ResponseStructure<Appointment>>(res, HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<List<Appointment>>> getAllAppointments(){
		ResponseStructure<List<Appointment>> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("All Appointment records fetched");
		res.setData(appointmentDao.getAllAppointments());
		return new ResponseEntity<ResponseStructure<List<Appointment>>>(res, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Appointment>> getAppointment(Integer appointmentId){
		ResponseStructure<Appointment> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Patient record fetched");
		res.setData(appointmentDao.getAppointment(appointmentId));
		return new ResponseEntity<ResponseStructure<Appointment>>(res, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Appointment>>> getAppointmentByDoctor(String doctorName){
		ResponseStructure<List<Appointment>> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("All Appointment records fetched");
		res.setData(appointmentDao.getAppointmentByDoctor(doctorName));
		return new ResponseEntity<ResponseStructure<List<Appointment>>>(res, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Appointment>>> getAppointmentByPatient(String patientName){
		ResponseStructure<List<Appointment>> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("All Appointment records fetched");
		res.setData(appointmentDao.getAppointmentByPatient(patientName));
		return new ResponseEntity<ResponseStructure<List<Appointment>>>(res, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Appointment>>> getAppointmentByStatus(Status status){
		ResponseStructure<List<Appointment>> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("All Appointment records fetched");
		res.setData(appointmentDao.getAppointmentByStatus(status));
		return new ResponseEntity<ResponseStructure<List<Appointment>>>(res, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Appointment>>> getAppointmentByDate(LocalDate date){
		ResponseStructure<List<Appointment>> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("All Appointment records fetched");
		res.setData(appointmentDao.getAppointmentByDate(date));
		return new ResponseEntity<ResponseStructure<List<Appointment>>>(res, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Appointment>> updateAppointmentStatus(Appointment appointment){
		ResponseStructure<Appointment> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.CREATED.value());
		res.setMessage("Department record updated");
		res.setData(appointmentDao.updateAppointmentStatus(appointment));
		return new ResponseEntity<ResponseStructure<Appointment>>(res, HttpStatus.CREATED);

	}
	
	public ResponseEntity<ResponseStructure<String>> cancelAppointment(Integer appointmentId){
		ResponseStructure<String> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.CREATED.value());
		res.setMessage("Department record updated");
		res.setData(appointmentDao.cancelAppointment(appointmentId));
		return new ResponseEntity<ResponseStructure<String>>(res, HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<Page<Appointment>>> getAppointmentByPagingAndSorting(int pageNumber, int pageSize, String field, String onBasisOf){
		ResponseStructure<Page<Appointment>> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Appointments with paging and sorting fetched");
		res.setData(appointmentDao.getAppointmentByPagingAndSorting(pageNumber, pageSize, field, onBasisOf));
		return new ResponseEntity<ResponseStructure<Page<Appointment>>>(res, HttpStatus.OK);
	}
}
