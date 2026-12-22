package com.app.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.app.entity.Employee;
import com.app.repository.EmployeeRepository;

@Component
public class TestRunner implements CommandLineRunner {
	@Autowired
	private EmployeeRepository repo;

	@Override
	public void run(String... args) throws Exception {
		
		Employee e = new Employee();
		e.setEmpName("Mohan");
		e.setEmpSal(2000.0);
		e.setEmpDept("Dev");
		repo.save(e);
		
		Employee e2 = new Employee();
		e2.setEmpName("RAM");
		e2.setEmpSal(5000.0);
		e2.setEmpDept("QA");
		repo.save(e2);
		
		Employee e3 = new Employee();
		e3.setEmpName("Rahul");
		e3.setEmpSal(6000.0);
		e3.setEmpDept("Dev");
		repo.save(e3);
	}

}
