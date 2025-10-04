package com.example.demo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.UserDTO;
import com.example.demo.model.User;
import com.example.demo.service.UserService;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/api/users")
public class UserController {
	private final UserService userService;

	public UserController(UserService userService) {
		this.userService = userService;
	}

	@GetMapping
	public ResponseEntity<List<UserDTO>> getAllUsers() {
		List<User> user = userService.getAllUsers();
		return ResponseEntity.ok(UserDTO.Convet(user));
	}

	@PostMapping("/register")
	public ResponseEntity<UserDTO> registerUser(@RequestBody User user) {
		User newUser =userService.register(user);
		return ResponseEntity.ok(new UserDTO(newUser));
	}

	@GetMapping("/id/{userId}")
	public ResponseEntity<UserDTO> getUserById(@PathVariable Long userId) {
		User user = userService.findById(userId);
		return ResponseEntity.ok(new UserDTO(user));
	}

	@GetMapping("/user/{username}")
	public ResponseEntity<UserDTO> getByUserName(@PathVariable String username) {

		User user = userService.findByUserName(username);
		return ResponseEntity.ok(new UserDTO(user));
	}

	@PutMapping("/{userId}")
	public ResponseEntity<UserDTO> updateUser(@PathVariable Long userId, @RequestBody User user) {
		  System.out.println("Received userId: " + userId); // Debugging line
		User updataUser = userService.updateUser(userId, user);
		return ResponseEntity.ok(new UserDTO(updataUser));
	}

	@DeleteMapping("/{userId}")
	public ResponseEntity<Boolean> deleteUser(@PathVariable Long userId) {
		boolean deleted = userService.deleteUser(userId);
		return ResponseEntity.ok(deleted);
	}

}
