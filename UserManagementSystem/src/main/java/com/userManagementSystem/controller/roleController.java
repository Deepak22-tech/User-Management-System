package com.userManagementSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.userManagementSystem.model.Roles;
import com.userManagementSystem.serviceDao.roleService;
import com.userManagementSystem.serviceDao.userService;

@RestController
public class roleController {
	
	@Autowired
	private roleService roleService;
	


	@PostMapping("/addRole")
	public Roles addroles(@RequestBody Roles roles) {
		
		
		return roleService.addroles(roles);
		
	}
	
	@GetMapping("/getRoles")
	public List<Roles> getAllRoles(){
		
		return roleService.getAllRoles();
	}
	
	
}
