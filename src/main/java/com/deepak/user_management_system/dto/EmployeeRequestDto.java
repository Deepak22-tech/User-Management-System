package com.deepak.user_management_system.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeRequestDto {

    @NotBlank(message = "Employee name is required")
    @Size(max = 50, message = "Name can not be grater than 50 character")
    private String name;

    @NotBlank(message = "Designation is required")
    private String designation;

    @Positive(message = "Salary must be greater than Zero")
    private long salary;

}
