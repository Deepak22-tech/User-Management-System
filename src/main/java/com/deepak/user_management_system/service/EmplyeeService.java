package com.deepak.user_management_system.service;

import com.deepak.user_management_system.dto.EmployeeRequestDto;
import com.deepak.user_management_system.dto.EmployeeResponseDto;

import java.util.List;

public interface EmplyeeService {

    public EmployeeResponseDto createEmployee(EmployeeRequestDto employee);

    public EmployeeResponseDto getEmployeeById(int id);

    public EmployeeResponseDto updateEmployeeById(int id, EmployeeRequestDto employeeRequestDto);

    public void deleteEmplyeebyId(int id);

    public List<EmployeeResponseDto> getAllEmployee ();

    public List<Integer> deleteAllEmployee();
}
