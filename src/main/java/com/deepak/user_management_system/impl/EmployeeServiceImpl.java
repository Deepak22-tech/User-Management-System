package com.deepak.user_management_system.impl;

import com.deepak.user_management_system.dto.EmployeeRequestDto;
import com.deepak.user_management_system.dto.EmployeeResponseDto;
import com.deepak.user_management_system.entity.Employee;
import com.deepak.user_management_system.exception.ResourceNotFoundException;
import com.deepak.user_management_system.repository.EmployeeRepo;
import com.deepak.user_management_system.service.EmplyeeService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeServiceImpl implements EmplyeeService {

    private final EmployeeRepo employeeRepo;

    public EmployeeServiceImpl(EmployeeRepo employeeRepo) {
        this.employeeRepo = employeeRepo;
    }

    @Override
    public EmployeeResponseDto createEmployee(EmployeeRequestDto employeeRequestDto) {

        Employee employee = new Employee();

        employee.setName(employeeRequestDto.getName());
        employee.setDesignation(employeeRequestDto.getDesignation());
        employee.setSalary(employeeRequestDto.getSalary());

        Employee savedEmployee = employeeRepo.save(employee);

        EmployeeResponseDto response = new EmployeeResponseDto();

        response.setId(savedEmployee.getId());
        response.setName(savedEmployee.getName());
        response.setDesignation(savedEmployee.getDesignation());
        response.setSalary(savedEmployee.getSalary());

        return response;
    }

    @Override
    public EmployeeResponseDto getEmployeeById(int id) {

        Employee employee =employeeRepo.findById(id).orElseThrow( () -> new ResourceNotFoundException("Employee not found with ID: " + id));
        EmployeeResponseDto responseDto = new EmployeeResponseDto();
        responseDto.setId(employee.getId());
        responseDto.setName(employee.getName());
        responseDto.setDesignation(employee.getDesignation());
        responseDto.setSalary(employee.getSalary());

        return responseDto;
    }

    @Override
    public EmployeeResponseDto updateEmployeeById(int id, EmployeeRequestDto employeeRequestDto) {

        Employee employee = employeeRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException(  "Employee not found with ID: " + id));
        employee.setName(employeeRequestDto.getName());
        employee.setDesignation(employeeRequestDto.getDesignation());
        employee.setSalary(employeeRequestDto.getSalary());

        Employee updatedEmployee = employeeRepo.save(employee);

        EmployeeResponseDto responseDto = new EmployeeResponseDto();
        responseDto.setId(updatedEmployee.getId());
        responseDto.setName(updatedEmployee.getName());
        responseDto.setDesignation(updatedEmployee.getDesignation());
        responseDto.setSalary(updatedEmployee.getSalary());

        return responseDto;
    }

    @Override
    public void deleteEmplyeebyId(int id) {

    }

    @Override
    public List<EmployeeResponseDto> getAllEmployee() {

        List<EmployeeResponseDto> employees = new ArrayList<>();
        List<Employee> employeeList = employeeRepo.findAll();

        for(Employee employee: employeeList){
            EmployeeResponseDto responseDto = new EmployeeResponseDto();
            responseDto.setId(employee.getId());
            responseDto.setName(employee.getName());
            responseDto.setDesignation(employee.getDesignation());
            responseDto.setSalary(employee.getSalary());
            employees.add(responseDto);
        }
        return employees;
    }

    @Override
    public List<Integer> deleteAllEmployee() {

        return null;
    }
}
