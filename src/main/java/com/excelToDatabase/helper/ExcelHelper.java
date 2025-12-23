package com.excelToDatabase.helper;

import com.excelToDatabase.dto.EmployeeDto;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class ExcelHelper {

    public static List<EmployeeDto> readExcel(MultipartFile file) {
        List<EmployeeDto> employees = new ArrayList<>();

        try (InputStream is = file.getInputStream();
             Workbook workbook = new XSSFWorkbook(is)) {

            Sheet sheet = workbook.getSheetAt(0);

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);

                if (row == null) continue;

                employees.add(EmployeeDto.builder()
                        .name(row.getCell(0).getStringCellValue())
                        .email(row.getCell(1).getStringCellValue())
                        .department(row.getCell(2).getStringCellValue())
                        .salary(row.getCell(3).getNumericCellValue())
                        .build());
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to read Excel file", e);
        }
        return employees;
    }
}
