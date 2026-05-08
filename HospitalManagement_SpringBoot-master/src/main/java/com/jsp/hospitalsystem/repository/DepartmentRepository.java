package com.jsp.hospitalsystem.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.hospitalsystem.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Integer>{
	Boolean existsByDepartmentName(String departmentName);
	Optional<Department> findByDepartmentName(String departmentName);
}
