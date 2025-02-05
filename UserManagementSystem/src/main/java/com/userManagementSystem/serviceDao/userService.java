package com.userManagementSystem.serviceDao;

import java.util.List;
import java.util.Optional;

import com.userManagementSystem.model.Roles;
import com.userManagementSystem.model.User;


public interface userService {

	public User saveUser(User user);
	
	public List<User> getAllUser();
	
	public Optional<User> getById(int id);
	
	public void deleteById(int id);
	
	public User updateUser(int id, User user);
	
	
	public User assignedRoleToUser(int userId, int roleId);	
	
	
	public User createUser(User user);
	 public String verify(User user);

	User register(User user);



	
}
