package com.deepak.user_management_system.repository;

import com.deepak.user_management_system.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepo extends JpaRepository<Employee, Integer> {
    Employee getEmployeeById(int id);
}
