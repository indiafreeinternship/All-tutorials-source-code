package com.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class HomeController {
	
	@RequestMapping(value="/emp",method = RequestMethod.GET)
	public String showEmp() {
		return "EmpPage";
	}
	
	@RequestMapping(value="/dash",method=RequestMethod.GET)
	public String showDashboard() {
		return "dashboard";
		
	}
	@RequestMapping(value="/save",method=RequestMethod.POST)
	public String saveUser() {
		return "userpage";
	}

}
