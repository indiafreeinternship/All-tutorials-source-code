package com.app.runner;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.app.entity.Employee;
import com.app.repository.EmployeeRepository;

@Component
public class TestRunner implements CommandLineRunner{
	@Autowired
	private EmployeeRepository  repo;

	@Override
	public void run(String... args) throws Exception {
		
		
		Employee e1 = new Employee(10,"AA",200.0,"DEV");
		Employee e2 = new Employee(11,"AB",500.0,"DEV");
		Employee e3 = new Employee(12,null,400.0,"QA");
		Employee e4 = new Employee(13,"AD",600.0,"QA");
		
		repo.saveAll(Arrays.asList(e1,e2,e3,e4));
		
		//repo.findByEmpSalLessThan(400.0).forEach(System.out::println);
		//repo.findByEmpNameIsNotNull().forEach(System.out::println);
		//repo.findByEmpDept("DEV").forEach(System.out::println);
		
		
	}

}
