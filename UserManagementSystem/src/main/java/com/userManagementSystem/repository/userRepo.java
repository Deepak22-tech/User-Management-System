package com.userManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.userManagementSystem.model.User;
import java.util.List;
import java.util.Optional;

@Repository
public interface userRepo extends JpaRepository<User, Integer>{

	User findUserByEmail(String email);
}
