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
import com.jsp.hospitalsystem.exception.AlreadyExistException;
import com.jsp.hospitalsystem.exception.IdNotFoundException;
import com.jsp.hospitalsystem.exception.NoRecordAvailableException;
import com.jsp.hospitalsystem.repository.DepartmentRepository;

@Repository
public class DepartmentDao {
	@Autowired
	DepartmentRepository departmentRepository;
	
	public Department saveDepartment(Department department) {
		if(departmentRepository.existsByDepartmentName(department.getDepartmentName()))
			throw new AlreadyExistException("Department already exist in DB");
		else
			return departmentRepository.save(department);
	}
	
	public List<Department> getAllDepartments(){
		List<Department> departments=departmentRepository.findAll();
		if(departments.isEmpty())
			throw new NoRecordAvailableException("DB is empty");
		else 
			return departments;
	}
	
	public Department getDepartment(Integer departmentId) {
		return departmentRepository.findById(departmentId).orElseThrow(()->new IdNotFoundException("Id "+departmentId+" does not exist in DB"));	
	}
	
	public Department updateDepartment(Department department) {
		if(department.getDepartmentId()==null)
			throw new IdNotFoundException("Id must be passed");
		return departmentRepository.findById(department.getDepartmentId()).orElseThrow(()->new IdNotFoundException("Id "+department.getDepartmentId()+" does not exist in DB"));
	}	
	
	public String deleteDepartment(Integer departmentId) {
		Optional<Department> opt = departmentRepository.findById(departmentId);
		if(opt.isPresent()) {
			departmentRepository.deleteById(departmentId);
			return "Record deleted";
		}
		else 
			throw new IdNotFoundException("Id "+departmentId+" does not exist in DB");
	}
	
	public Department getDepartmentByName(String departmentName) {
		return departmentRepository.findByDepartmentName(departmentName).orElseThrow(()->new IdNotFoundException("Department "+departmentName+" does not exist in DB"));	
	}
	
	public Page<Department> getDepartmentByPagingAndSorting(int pageNumber, int pageSize, String field, String onBasisOf){
		if(onBasisOf.equals("ascending")) {
			Page<Department> page=departmentRepository.findAll(PageRequest.of(pageNumber, pageSize, Sort.by(field).ascending()));
			if(page.isEmpty())
				throw new NoRecordAvailableException("DB is empty");
			else {
				return page;
			}
		}
		else {
			Page<Department> page=departmentRepository.findAll(PageRequest.of(pageNumber, pageSize, Sort.by(field).descending()));
			if(page.isEmpty())
				throw new NoRecordAvailableException("DB is empty");
			else {
				return page;
			}
		}	
	}
}
