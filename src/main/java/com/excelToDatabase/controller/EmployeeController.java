package com.excelToDatabase.controller;

import lombok.RequiredArgsConstructor;
import com.excelToDatabase.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/excel")
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping("/upload")
    public ResponseEntity<String> uploadExcel(@RequestParam("file") MultipartFile file) {
        employeeService.update(file);
        return ResponseEntity.ok("Excel has been uploaded");
    }
}
