package com.app.service;

import org.springframework.stereotype.Service;

import com.app.DTO.LoginDTO;
import com.app.DTO.RegisterDTO;

@Service
public interface AuthService {

	void registerService(RegisterDTO dto);
	
	void loginService(LoginDTO dto);
	
}
