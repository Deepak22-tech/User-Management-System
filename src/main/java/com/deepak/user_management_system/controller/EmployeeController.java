package com.deepak.user_management_system.controller;

import com.deepak.user_management_system.dto.EmployeeRequestDto;
import com.deepak.user_management_system.dto.EmployeeResponseDto;
import com.deepak.user_management_system.impl.EmployeeServiceImpl;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeServiceImpl service;

    public EmployeeController(EmployeeServiceImpl service) {
        this.service = service;
    }

    @PostMapping("/createEmployee")
    public ResponseEntity<EmployeeResponseDto> createEmployee(@Valid @RequestBody EmployeeRequestDto employeeRequestDto){
        EmployeeResponseDto response =  service.createEmployee(employeeRequestDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

    @GetMapping("/getEmployee/{id}")
    public ResponseEntity<EmployeeResponseDto> getEmployeeById(@PathVariable int id){

        EmployeeResponseDto responseDto = service.getEmployeeById(id);

        return ResponseEntity.status(HttpStatus.FOUND).body(responseDto);
    }

    @PutMapping("/updateEmployee/{id}")
    public ResponseEntity<EmployeeResponseDto> updateEmployeeById(@PathVariable int id, @Valid @RequestBody EmployeeRequestDto employeeRequestDto){

        EmployeeResponseDto responseDto = service.updateEmployeeById(id, employeeRequestDto);

        return ResponseEntity.status(HttpStatus.OK).body(responseDto);

    }

    @GetMapping("/getEmployee")
    public ResponseEntity<List<EmployeeResponseDto>> getAllEmployee(){

        List<EmployeeResponseDto> employeeList = service.getAllEmployee();

    return ResponseEntity.status(HttpStatus.OK).body(employeeList);
    }

}
