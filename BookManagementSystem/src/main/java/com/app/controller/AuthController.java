package com.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.app.service.AuthService;

@Controller
public class AuthController {
	
	private AuthService service;

	public AuthController(AuthService service) {
		super();
		this.service = service;
	}
	
	@GetMapping("/login")
	public String loginForm() {
		return "login";
	}

}
