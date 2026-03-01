package com.app.confg;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
		
		http.csrf(csrf -> csrf.disable())
		.authorizeHttpRequests(auth -> auth.requestMatchers("/login","/register")
				.permitAll().anyRequest().authenticated());
		
		http.formLogin(form -> 
				form.loginPage("/login")
				.loginProcessingUrl("/login")
				.defaultSuccessUrl("/home",true)
				.failureUrl("/login?error=true")
				.permitAll()
				
				
				).logout(logout -> logout.logoutSuccessUrl("/login?logout"));			
		return http.build();
		
	}
	
	
	@Bean
	public PasswordEncoder passwordencoder() {
		return new BCryptPasswordEncoder();
	}

}
