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
import com.jsp.hospitalsystem.entity.Appointment;
import com.jsp.hospitalsystem.entity.Department;
import com.jsp.hospitalsystem.service.DepartmentService;

@RestController
@RequestMapping("/department")
public class DepartmentController {
	
	@Autowired
	DepartmentService departmentService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Department>> saveDepartment(@RequestBody Department department){
		return departmentService.saveDepartment(department);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Department>>> getAllDepartments(){
		return departmentService.getAllDepartments();
	}
	
	@GetMapping("/{departmentId}")
	public ResponseEntity<ResponseStructure<Department>> department(@PathVariable Integer departmentId){
		return departmentService.getDepartment(departmentId);
	}
	
	@PutMapping
	public ResponseEntity<ResponseStructure<Department>> updateDepartment(@RequestBody Department department){
		return departmentService.updateDepartment(department);
	}
	
	@DeleteMapping
	public ResponseEntity<ResponseStructure<String>> deleteDepartment(@PathVariable Integer departmentId){
		return departmentService.deleteDepartment(departmentId);
	}
	
	@GetMapping("/byname")
	public ResponseEntity<ResponseStructure<Department>> getDepartmentByName(@PathVariable String departmentName){
		return departmentService.getDepartmentByName(departmentName);
	}
	
	@GetMapping("/pagingandsorting/{pageNumber}/{pageSize}/{field}/{onBasisOf}")
	public ResponseEntity<ResponseStructure<Page<Department>>> getDepartmentByPagingAndSorting(@PathVariable int pageNumber, @PathVariable int pageSize, @PathVariable String field, @PathVariable String onBasisOf){
		return departmentService.getDepartmentByPagingAndSorting(pageNumber, pageSize, field, onBasisOf);
	}
}
