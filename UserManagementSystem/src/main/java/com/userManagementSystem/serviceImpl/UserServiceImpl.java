package com.userManagementSystem.serviceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.userManagementSystem.model.Roles;
import com.userManagementSystem.model.User;
import com.userManagementSystem.repository.roleRepo;
import com.userManagementSystem.repository.userRepo;
import com.userManagementSystem.serviceDao.userService;


@Service
public class UserServiceImpl implements userService{
	
	@Autowired
	private userRepo repo;
	
	@Autowired
	private roleRepo roleRepo;
	
    @Autowired
    AuthenticationManager authManager;
    
    @Autowired
    private JWTService jwtService;
	
	
	 private BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder(12);
	
	List<User> li= new ArrayList<User>();

	@Override
	 public User register(User user) {
	        user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
	        repo.save(user);
	        return user;
	    }

	    public String verify(User user) {
	        Authentication authentication = authManager.authenticate(new UsernamePasswordAuthenticationToken(user.getEmail(), user.getPassword()));
	        if (authentication.isAuthenticated()) {
	            return jwtService.generateToken(user.getEmail());
	        } else {
	            return "fail";
	        }
	    }
	@Override
	public List<User> getAllUser() {
		
		List<User> userList=repo.findAll();
		
		return userList;
	}


	@Override
	public Optional<User> getById(int id) {
		
		return repo.findById(id);
	}


	@Override
	public void deleteById(int id) {
		
		repo.deleteById(id);;
	}


	@Override
	public User updateUser(int id, User updatedUser) {
		// TODO Auto-generated method stub
		 Optional<User> existingUser = repo.findById(id);
	        if (existingUser.isPresent()) {
	            User user = existingUser.get();
	            user.setName(updatedUser.getName());
	            user.setEmail(updatedUser.getEmail());
	            user.setPassword(updatedUser.getPassword());
	            user.setAssignedRole(updatedUser.getAssignedRole());
	            return repo.save(user);
	        } else {
	            throw new RuntimeException("User not found");
	        }
	    
		
		
		
	}


	

	@Override
	public User assignedRoleToUser(int userId, int roleId) {
		// TODO Auto-generated method stub
		List<Roles> roleList=null;

		User user= repo.findById(userId).get();
		Roles roles=roleRepo.findById(roleId).get();
		
		roleList=user.getAssignedRole();
		roleList.add(roles);
		user.setAssignedRole(roleList);
		return repo.save(user);
		
		
	}


	@Override
	public User createUser(User user) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public User saveUser(User user) {
		// TODO Auto-generated method stub
		return null;
	}


	

	
	
	
}
