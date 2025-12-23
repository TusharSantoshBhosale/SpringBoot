package com.excelToDatabase.mapper;

import com.excelToDatabase.dto.EmployeeDto;
import com.excelToDatabase.entity.Employee;

public class EmployeeMapper {
    public static Employee toEntity(EmployeeDto employeeDto)
    {
        return Employee.builder()
                .name(employeeDto.getName())
                .email(employeeDto.getEmail())
                .department(employeeDto.getDepartment())
                .salary(employeeDto.getSalary())
                .build();
    }
}
