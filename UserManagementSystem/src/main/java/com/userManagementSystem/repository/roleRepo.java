package com.userManagementSystem.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.userManagementSystem.model.Roles;
import com.userManagementSystem.model.User;

public interface roleRepo extends JpaRepository<Roles, Integer>{

	Optional<Roles> findByName(String name);
}
