package com.userManagementSystem.serviceDao;

import java.util.List;

import com.userManagementSystem.model.Roles;

public interface roleService {
	

	public Roles addroles(Roles roles);
	
	public List<Roles> getAllRoles();


}
