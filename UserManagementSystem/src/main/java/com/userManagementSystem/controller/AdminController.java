package com.userManagementSystem.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.userManagementSystem.model.User;
import com.userManagementSystem.serviceDao.userService;

@RestController
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

	@Autowired
	private userService service;
	

	@GetMapping("/user")
	public List< User> getAllUser() {
		
		return service.getAllUser();
	}


	@GetMapping("/user/{id}")
	public Optional<User> getUser(@PathVariable("id")int id) {
		
		return service.getById(id);
	}
	
	@DeleteMapping("/delete/{id}")
	public void deleteUser(@PathVariable("id")int id){
		
		 service.deleteById(id);
	}
	
	@PutMapping("/update/{id}")
	public void putMethodName(@PathVariable("id") int id, @RequestBody User user) {
		
		service.updateUser(id, user);
	}
	
	
	

	@PutMapping("/{id}/role/{roleId}")
	public User assignedRoleToUser(@PathVariable("id") int userId ,@PathVariable("roleId") int roleId) {
		
		return service.assignedRoleToUser(userId, roleId);
	}
}
