package com.example.demo.DTO;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import com.example.demo.model.Role;
import com.example.demo.model.User;

public class UserDTO {

	private Long id;
	private String name;
	private String email;
	private Set<Role> roles;
	
	public UserDTO(User user) {
		this.id = user.getId();
		this.name = user.getUsername();
		this.email = user.getEmail();
		this.roles = user.getRoles();
	}
	
	public UserDTO() {
		super();
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}
	
	public Set<Role> getRoles() {
		return roles;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	private void setRole(Set<Role> roles) {
		this.roles = roles;
	}

	public static List<UserDTO> Convet(List<User> user) {
		List<UserDTO> userDTOs = new ArrayList<>();
		for (User i : user) {
			UserDTO sDto = new UserDTO();
			sDto.setId(i.getId());
			sDto.setName(i.getUsername());
			sDto.setEmail(i.getEmail());
			sDto.setRole(i.getRoles());

			userDTOs.add(sDto);
		}
		return userDTOs;

	}


}
