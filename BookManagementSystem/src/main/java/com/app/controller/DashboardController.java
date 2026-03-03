package com.app.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

	@GetMapping("/dashboard")
	public String getDashboard(Authentication auth) {
		
		
		String role = auth.getAuthorities().iterator().next().getAuthority();
		
		
		if(role.equals("ROLE_ADMIN")) {
			return "redirect:/admin";
		}else if(role.equals("ROLE_SELLER")){
			return "redirect:/seller";
		}else if(role.equals("ROLE_BUYER")) {
			return "redirect:/buyer";
		}
		
		return "login";
		
	}
	
	
	
}
