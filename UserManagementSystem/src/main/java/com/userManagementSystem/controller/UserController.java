package com.userManagementSystem.controller;

import org.springframework.web.bind.annotation.RestController;



import com.userManagementSystem.model.User;
import com.userManagementSystem.serviceDao.userService;

import jakarta.validation.Valid;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RequestMapping("/user")
@RestController
public class UserController {
	
    @Autowired
    private userService service;


	 @GetMapping("/")
	    public String welcome() {
	        // Encrypt password before saving
	       // user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
	       
	        return "User welcome!";
	    }
	 

	    @PostMapping("/register")
	    public User register(@Valid  @RequestBody User user) {
	        return service.register(user);

	    }

	    @PostMapping("/login")
	    public String login(@RequestBody User user) {

	        return service.verify(user);
	    }


	
	
	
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
