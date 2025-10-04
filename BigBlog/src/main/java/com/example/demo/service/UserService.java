package com.example.demo.service;


import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.model.Role;
import com.example.demo.model.User;
import com.example.demo.repository.RoleRepository;
import com.example.demo.repository.UserRepository;

@Service
public class UserService {
	
	private UserRepository userRepository;
	private RoleRepository roleRepository;
	private PasswordEncoder passwordEncoder;

	public UserService(UserRepository userRepository, RoleRepository roleRepository,  PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.roleRepository = roleRepository;
		this.passwordEncoder = passwordEncoder;
	}
	
	public User register(User user) {
		if(userRepository.findByUsername(user.getUsername()).isPresent()) {
			throw new RuntimeException("userName is already taken");
		}
		
		if(userRepository.findByEmail(user.getEmail()).isPresent()) {
			throw new RuntimeException("Email is already in use.");
		}

		user.setPassword(passwordEncoder.encode(user.getPassword()));

		Role defaultRole = roleRepository.findByName("ROLE_USER");

	    Set<Role> roles = new HashSet<>();
	    for (Role role : user.getRoles()) {
	        Role existingRole = roleRepository.findById(role.getId())
	               .orElse(defaultRole);
	        roles.add(existingRole);
	    }
	    if (roles.isEmpty()) {
			roles.add(defaultRole);
		}

	    // Assign fetched roles to the user
	    user.setRoles(roles);
	    
	    // Save the user
	    return userRepository.save(user);
	}
	
	
	
	
	public User findById(Long userId) {
		return userRepository.findById(userId)
				.orElseThrow(() -> new RuntimeException("User not found with userId: " + userId));
	}
	
	public User findByUserName(String username) {
		return userRepository.findByUsername(username)
				.orElseThrow(() -> new RuntimeException("User not found with username: " + username));
		
	}

	
	public User findByEmail(String email) {
		return userRepository.findByEmail(email)
				.orElseThrow(() -> new RuntimeException("User not found with email: " + email));
	}
	
	public List<User> getAllUsers(){
		return userRepository.findAll()	;
	}
	
	public boolean deleteUser(Long userID) {
		if (userRepository.findById(userID).isPresent()) {
			userRepository.deleteById(userID);
			return true;
		} else {
			throw  new RuntimeException("there is something wrong");
		}
	}

	public User updateUser(Long userId, User user) {
		User newuser = userRepository.findById(userId)
				.orElseThrow(() -> new RuntimeException("User not found"));

		newuser.setUsername(user.getUsername());
		newuser.setEmail(user.getEmail());
		newuser.setPassword(user.getPassword());
		newuser.setRoles(user.getRoles());

		return userRepository.save(newuser);
	}

	
}
