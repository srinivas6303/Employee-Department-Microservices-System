package com.srinivas.employee_service.service;

import com.srinivas.employee_service.Clients.DepartmentClient;
import com.srinivas.employee_service.dto.DeptDto;
import com.srinivas.employee_service.dto.EmpDto;
import com.srinivas.employee_service.dto.EmployeeResponse;
import com.srinivas.employee_service.entity.Employee;
import com.srinivas.employee_service.repo.EmpRepo;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EmpService {
    private final DepartmentClient departmentClient;
    private final EmpRepo empRepo;

    public Employee save(Employee employee){
        empRepo.save(employee);
        return employee;
    }

    public Employee getEmployeeById(long id){
        Optional<Employee> employee=empRepo.findById(id);
        return  employee.orElse(null);
    }

    public EmployeeResponse getFullDetails(long id){
       Employee employee=empRepo.findById(id).orElseThrow();
       EmpDto empDto=new EmpDto(employee.getId(),employee.getName());

       DeptDto deptDto=departmentClient.get(employee.getDeptId());

        return new EmployeeResponse(empDto,deptDto);
    }
}
