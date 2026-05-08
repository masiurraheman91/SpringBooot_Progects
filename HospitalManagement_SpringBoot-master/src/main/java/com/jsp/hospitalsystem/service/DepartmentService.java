package com.jsp.hospitalsystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.jsp.hospitalsystem.dao.DepartmentDao;
import com.jsp.hospitalsystem.dto.ResponseStructure;
import com.jsp.hospitalsystem.entity.Appointment;
import com.jsp.hospitalsystem.entity.Department;

@Service
public class DepartmentService {
	@Autowired
	DepartmentDao departmentDao;
	
	public ResponseEntity<ResponseStructure<Department>> saveDepartment(Department department){
		ResponseStructure<Department> res=new ResponseStructure<Department>();
		res.setStatusCode(HttpStatus.CREATED.value());
		res.setMessage("Department record inserted");
		res.setData(departmentDao.saveDepartment(department));
		return new ResponseEntity<ResponseStructure<Department>>(res, HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<List<Department>>> getAllDepartments(){
		ResponseStructure<List<Department>> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("All Department record fetched");
		res.setData(departmentDao.getAllDepartments());
		return new ResponseEntity<ResponseStructure<List<Department>>>(res, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Department>> getDepartment(Integer departmentId){
		ResponseStructure<Department> res=new ResponseStructure<Department>();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Department record fetched");
		res.setData(departmentDao.getDepartment(departmentId));
		return new ResponseEntity<ResponseStructure<Department>>(res, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Department>> updateDepartment(Department department){
		ResponseStructure<Department> res=new ResponseStructure<Department>();
		res.setStatusCode(HttpStatus.CREATED.value());
		res.setMessage("Department record updated");
		res.setData(departmentDao.updateDepartment(department));
		return new ResponseEntity<ResponseStructure<Department>>(res, HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<String>> deleteDepartment(Integer departmentId){
		ResponseStructure<String> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Success");
		res.setData(departmentDao.deleteDepartment(departmentId));
		return new ResponseEntity<ResponseStructure<String>>(res, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Department>> getDepartmentByName(String departmentName){
		ResponseStructure<Department> res=new ResponseStructure<Department>();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Department record fetched");
		res.setData(departmentDao.getDepartmentByName(departmentName));
		return new ResponseEntity<ResponseStructure<Department>>(res, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Page<Department>>> getDepartmentByPagingAndSorting(int pageNumber, int pageSize, String field, String onBasisOf){
		ResponseStructure<Page<Department>> res=new ResponseStructure();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Departments with paging and sorting fetched");
		res.setData(departmentDao.getDepartmentByPagingAndSorting(pageNumber, pageSize, field, onBasisOf));
		return new ResponseEntity<ResponseStructure<Page<Department>>>(res, HttpStatus.OK);
	}
	
}
