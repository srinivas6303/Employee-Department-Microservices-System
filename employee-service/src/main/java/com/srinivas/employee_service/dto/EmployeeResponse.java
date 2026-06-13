package com.srinivas.employee_service.dto;

import com.srinivas.employee_service.entity.Employee;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeResponse {
    EmpDto empDto;
    DeptDto deptDto;
}
