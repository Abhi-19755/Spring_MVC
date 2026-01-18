package com.demo.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.demo.model.Student;
import com.demo.service.StudentService;

@Controller
public class StudentController {
	
	private StudentService  service;
	
	public StudentController (StudentService service) {
		this.service = service;
	}
	
	
	@RequestMapping("/register")
	public String getForm() {
		return "register";
		
	}
	
	@RequestMapping("/login")
	public String getLogin() {
		return "login";
	}
	
	
	@RequestMapping("/validate")
	public String validate(@RequestParam("email") String email, @RequestParam("password") String password,Model m) {
	
		
		  if ("admin@gmail.com".equals(email) && "admin@123".equals(password)) {
		        return "adminDashboard";
		    }
		  
		
		  Student s = service.validate(email, password);
		
		   if (s == null) {
		        m.addAttribute("error", "Invalid email or password");
		        return "login";
		    }

		  

		    m.addAttribute("students", s);
		    return "studentDashboard";
	}
	
	
	@RequestMapping("/add")
	public String add(@ModelAttribute Student stu) {
		service.addStudent(stu);
		
		return "redirect:/register";
	}
	
	@RequestMapping("/students")
	public String getAllStudents(Model m) {
		
		List<Student> students = service.getAllStudents();
		
		m.addAttribute("students",students);
		
		System.out.println("getallStudents method invoked");
		
		return "students";
		
	}
	
	@RequestMapping("/delete/{id}")
	public String deleteStudent(@PathVariable("id") int id) {


	    service.deleteStudent(id);
	    return "redirect:/students";
	}
	
	@RequestMapping("/edit/{id}")
	public String editform(@PathVariable("id") int id, Model model) {

	    Student stu = service.getStudentById(id);

	    model.addAttribute("student", stu);
	    
	   System.out.println("editform api invoked");
	    
	    return "edit";
	}

	
	
	@RequestMapping("/edit/update")
	public String updateStudent(@ModelAttribute Student stu) {
		
		service.updateStudent(stu);
		
	    return "redirect:/students";

	}
	
}
