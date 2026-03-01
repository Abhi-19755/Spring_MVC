package com.app.serviceimple;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.app.DTO.UserDTO;
import com.app.entity.BookEntity;
import com.app.entity.UserEntity;
import com.app.repo.UserRepo;
import com.app.service.UserService;

@Service
public class UserServiceImple implements UserService {
	
	private UserRepo userRepo;
	
	

	public UserServiceImple(UserRepo userRepo) {
		
		this.userRepo = userRepo;
	}

	@Override
	public UserDTO addUser(UserDTO dto) {
		
		UserEntity user = new UserEntity();
		
		user.setName(dto.getName());
		user.setEmail(dto.getEmail());
		user.setRole(dto.getRole());
		user.setActive(dto.isActive());
		
		UserEntity saveUser = userRepo.save(user);
		
		return mapToResponse(saveUser);
	}

	@Override
	public List<UserDTO> getAllUsers() {
		
		return userRepo.findAll().stream().map(this::mapToResponse).collect(Collectors.toList());
	
	}
	

	@Override
	public UserDTO getUserById(long id) {
		
		UserEntity getUser = userRepo.findById(id)
			.orElseThrow(()-> new RuntimeException("user not found"));
		
		return mapToResponse(getUser);
	}

	@Override
	public UserDTO getUserByEmail(String email) {
		
		userRepo.findByEmail(email).orElseThrow(()-> new RuntimeException("user not found"));
		
		return null;
	}

	@Override
	public UserDTO updateUser(long id, UserDTO dto) {
		
		UserEntity user = new UserEntity();
		
		user.setName(dto.getName());
		user.setEmail(dto.getEmail());
		user.setMobileNumber(dto.getMobileNumber());
		
		UserEntity saveUser = userRepo.save(user);
		
		return mapToResponse(saveUser);
	}

	@Override
	public void deleteUser(long id) {

		userRepo.deleteById(id);
		
	}
	
	
	private UserDTO mapToResponse(UserEntity user) {
		
		UserDTO dto = new UserDTO();
		
		dto.setId(user.getId());
		dto.setName(user.getName());
		dto.setEmail(user.getEmail());
		dto.setRole(user.getRole());
		dto.setActive(user.isActive());
		
		
		return dto;
		
	}
	

}
