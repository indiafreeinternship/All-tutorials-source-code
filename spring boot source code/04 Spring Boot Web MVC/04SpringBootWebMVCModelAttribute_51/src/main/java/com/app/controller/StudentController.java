package com.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.app.bean.Student;

@Controller
public class StudentController {

	@GetMapping("/show")
	public String showRegister() {
		return "StudentRegister";
		
	}
	
	@PostMapping("/register")
	public String showData(@ModelAttribute Student student, Model model) {
		model.addAttribute("student",student);
		return "StudentData";
	}
	
	
}
