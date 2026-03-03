package com.app.confg;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
		
		http.csrf(csrf -> csrf.disable())
		.authorizeHttpRequests(auth -> auth.requestMatchers("/login","/register")
				.permitAll()
				
				.requestMatchers("/admin/**").hasRole("ADMIN")
				.requestMatchers("/buyer/**").hasRole("BUYER")
				.requestMatchers("/seller/**").hasRole("SELLER")
				
				.anyRequest().authenticated());
		
		http.formLogin(form -> 
				form.loginPage("/login")
				.loginProcessingUrl("/login")
				.defaultSuccessUrl("/dashboard",true)
				.failureUrl("/login?error=true")
				.permitAll()
				
				
				).logout(logout -> logout.logoutSuccessUrl("/login?logout"));			
		return http.build();
		
	}
	
	
//	@Bean
//    public UserDetailsService userDetailsService(PasswordEncoder encoder) {
//
//        UserDetails admin = User.builder()
//                .username("admin@gmail.com")
//                .password(encoder.encode("admin123"))
//                .roles("ADMIN")
//                .build();
//
//        return new InMemoryUserDetailsManager(admin);
//    }

	
	@Bean
	public PasswordEncoder passwordencoder() {
		return new BCryptPasswordEncoder();
	}

}
