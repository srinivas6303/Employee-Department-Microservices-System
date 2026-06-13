package com.srinivas.employee_service.controller;

import com.srinivas.employee_service.dto.EmployeeResponse;
import com.srinivas.employee_service.entity.Employee;
import com.srinivas.employee_service.service.EmpService;
import lombok.AllArgsConstructor;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employee")
@AllArgsConstructor
public class EmpController {

    private final EmpService empService;
    private final Environment environment;

    @PostMapping("/save")
    public ResponseEntity<Employee> save(@RequestBody Employee employee){
        return new ResponseEntity<>(empService.save(employee), HttpStatus.CREATED);
    }

    @GetMapping("/getById/{id}")
    public ResponseEntity<Employee> getById(@PathVariable("id") long id){
        return new ResponseEntity<>(empService.getEmployeeById(id),HttpStatus.FOUND);
    }

    @GetMapping("/getFullDetails/{id}")
    public ResponseEntity<EmployeeResponse> get(@PathVariable long id){
        System.out.println("PORT NO: "+environment.getProperty("server.port"));
        return new ResponseEntity<>(empService.getFullDetails(id),HttpStatus.FOUND);
    }
}
