package com.app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.app.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer>{

	//select * from emptab where esal<?
	List<Employee> findByEmpSalLessThan(Double esal);
	
	//select * from emptab where ename is not null
	List<Employee> findByEmpNameIsNotNull();
	
	List<Employee> findByEmpDept(String dept);
	
	
	
}
