package com.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.app.bean.Employee;

@Controller
public class EmployeeController {

	//@RequestMapping(value="/show", method=RequestMethod.GET)
	@RequestMapping(value="/show")
	public String show(Model model) {
		model.addAttribute("eid",101);
		model.addAttribute("ename","Priya");
		return "emppage";
	}
	
	//@RequestMapping(value="/emp")
	@GetMapping("/emp")
	public String showEmp(Model model) {
		Employee emp = new Employee(101,"Divya",30000.0);
		model.addAttribute("employee",emp);
		return "empui";
	}
	
	
	
}
