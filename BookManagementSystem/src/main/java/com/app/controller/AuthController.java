package com.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.app.DTO.RegisterDTO;
import com.app.service.AuthService;



@Controller
public class AuthController {
	
	@Autowired
	private AuthService AuthService;
	
	private RegisterDTO userDTO;
	
	
	@GetMapping("/login")
	public String loginForm() {
		return "login";
	}
	
	@GetMapping("/register")
	public String registerForm(Model m) {
		m.addAttribute("user", new RegisterDTO());
		return "register";
	}
	
	
	@PostMapping("/register")
	public String registerUser(@ModelAttribute RegisterDTO regDTO, Model m) {
		AuthService.registerService(regDTO);
		return "redirect:/login?registered";
	}
	
	
	

}
