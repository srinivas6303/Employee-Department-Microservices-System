package com.srinivas.department_service.controller;

import com.srinivas.department_service.entity.Department;
import com.srinivas.department_service.service.DeptService;
import lombok.AllArgsConstructor;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/department")
@AllArgsConstructor
public class DeptController {

    private DeptService deptService;
    private Environment environment;

    @PostMapping("/save")
    public ResponseEntity<Department> save(@RequestBody Department department) {
        return new ResponseEntity<>(
                deptService.save(department),
                HttpStatus.CREATED
        );
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<Department> get(@PathVariable long id) {
        System.out.println("PORT NO: " + environment.getProperty("server.port"));
        return new ResponseEntity<>(
                deptService.get(id),
                HttpStatus.OK
        );

    }
}