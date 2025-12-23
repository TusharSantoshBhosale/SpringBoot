package com.excelToDatabase.service.impl;

import com.excelToDatabase.dto.EmployeeDto;
import com.excelToDatabase.entity.Employee;
import com.excelToDatabase.helper.ExcelHelper;
import lombok.RequiredArgsConstructor;
import com.excelToDatabase.mapper.EmployeeMapper;
import com.excelToDatabase.repository.EmployeeRepository;
import com.excelToDatabase.service.EmployeeService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    @Override
    @Transactional
    public void update(MultipartFile multipartFile)
    {
        List<EmployeeDto> dtoList = ExcelHelper.readExcel(multipartFile);

        List<Employee> employees = dtoList.stream().map(EmployeeMapper::toEntity).toList();
        employeeRepository.saveAll(employees);
    }
}
