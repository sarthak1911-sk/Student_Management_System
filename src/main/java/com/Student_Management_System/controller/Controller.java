package com.Student_Management_System.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.Student_Management_System.entity.Student;
import com.Student_Management_System.service.Services;

@org.springframework.stereotype.Controller
public class Controller {

	@Autowired
	private Services s;
	
	@GetMapping("/students")
	public String getAllStudents(Model model) {
		model.addAttribute("students", s.getallstud());
		return "students";
	}
	
	@GetMapping("/students/new")
	public String createStudentForm(Model model) {
		Student s=new Student();
		model.addAttribute("student", s);
		return "create-student";
	}
	
	@PostMapping("/students")
	public String saveStudent(@ModelAttribute("student") Student s1) {
		
		s.saveStudent(s1);
		return "redirect:/students";
	}
	
	@GetMapping("students/edit/{id}")
	public String editStudentForm(@PathVariable int id,Model model) {
		model.addAttribute("student",s.getById(id));
		return "edit_student";
	}
	
	
	@PostMapping("students/edit/{id}")
	public String updateStudent(@PathVariable int id,@ModelAttribute("student")Student s1) {
		Student e=s.getById(id);
		e.setFirst_name(s1.getFirst_name());
		e.setLast_name(s1.getLast_name());
		e.setEmail(s1.getEmail());
		s.saveStudent(e);
		
		return "redirect:/students";
	}
		
	
		@GetMapping("/students/{id}")
		public String deleteByd(@PathVariable int id) {
			s.deleteById(id);
			return "redirect:/students";
		}
	
	
}
