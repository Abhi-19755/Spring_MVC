	package com.app.service;
	
	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.security.core.userdetails.User;
	import org.springframework.security.core.userdetails.UserDetails;
	import org.springframework.security.core.userdetails.UserDetailsService;
	import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
	
	import com.app.entity.UserEntity;
	import com.app.repo.UserRepo;
	
	@Service
	public class LoginService implements UserDetailsService {
	
	    @Autowired
	    private UserRepo userrepo;
	    
	    @Autowired
	    private PasswordEncoder encoder;
	
	    @Override
	    public UserDetails loadUserByUsername(String email)
	            throws UsernameNotFoundException {
	    	
	    	
	    	 if (email.equals("admin@gmail.com")) {

	             return User.builder()
	                     .username("admin@gmail.com")
	                     .password(encoder.encode("admin123"))
	                     .roles("ADMIN")
	                     .build();
	         }
	
	        UserEntity user = userrepo.findByEmail(email)
	                .orElseThrow(() ->
	                        new UsernameNotFoundException("User not found with email: " + email));
	
	        return User.builder()
	                .username(user.getEmail())         
	                .password(user.getPassword())     
	                .roles(user.getRole().name())     
	                .build();
	    }
	}