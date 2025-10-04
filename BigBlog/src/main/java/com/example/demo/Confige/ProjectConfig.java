package com.example.demo.Confige;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class ProjectConfig {

	@Bean
	public PasswordEncoder passwordEncoder() {
	    return new BCryptPasswordEncoder();
	}
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
	    return http
	        .authorizeHttpRequests(auth -> auth
	            .requestMatchers("/**").permitAll() // Allow all requests
	        )
	        .csrf(csrf -> csrf.disable()) // Disable CSRF for APIs
	        .formLogin(form -> form.disable()) // Disable form login
	        .httpBasic(basic -> basic.disable()) // Disable basic authentication
	        .build();
	}

}
