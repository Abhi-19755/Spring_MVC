package com.app.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.app.DTO.LoginDTO;
import com.app.DTO.RegisterDTO;
import com.app.entity.UserEntity;
import com.app.repo.UserRepo;
import com.app.service.AuthService;

@Service
public class AuthServiceImple implements AuthService{
	
	@Autowired
    private UserRepo userRepo;
    
	@Autowired
    private PasswordEncoder passwordEncoder;


	@Override
	public void registerService(RegisterDTO dto) {
		
		UserEntity user = new UserEntity();
		
		user.setName(dto.getName());
		user.setEmail(dto.getEmail());
		user.setPassword(passwordEncoder.encode(dto.getPassword()));
		user.setMobileNumber(dto.getMobileNumber());
		user.setRole(dto.getRole());
		user.setActive(true);

		userRepo.save(user);
		
	}

	@Override
	public void loginService(LoginDTO dto) {
		
		
	}

    
	
	
}
