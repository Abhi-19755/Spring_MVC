package com.app.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.app.DTO.UserDTO;
import com.app.entity.UserEntity;

@Service
public interface UserService {
	
	
	public UserDTO addUser(UserDTO user);
	public List<UserDTO> getAllUsers();
	public UserDTO getUserById(long id);
	public UserDTO getUserByEmail(String email);
	public UserDTO updateUser(long id, UserDTO user); 
	public void deleteUser(long id);

}
