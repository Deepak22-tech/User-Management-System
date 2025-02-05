package com.userManagementSystem.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.userManagementSystem.model.Roles;
import com.userManagementSystem.repository.roleRepo;
import com.userManagementSystem.serviceDao.roleService;

@Service
public class RoleServiceImpl implements roleService{

	@Autowired
	private roleRepo roleRepo;
	
	@Override
	public Roles addroles(Roles roles) {
		Roles roles1= roleRepo.save(roles);
		return roles1;
	}


	@Override
	public List<Roles> getAllRoles() {
		// TODO Auto-generated method stub
		List<Roles> roleList = roleRepo.findAll();
		return roleList;
	}


}
