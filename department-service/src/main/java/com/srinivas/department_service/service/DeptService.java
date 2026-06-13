package com.srinivas.department_service.service;

import com.srinivas.department_service.entity.Department;
import com.srinivas.department_service.repo.DeptRepo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@Service
@AllArgsConstructor
public class DeptService {

    private DeptRepo deptRepo;

    public Department save(Department department){
        deptRepo.save(department);
        return department;
    }

    public Department get(long id){
        Optional<Department> department=deptRepo.findById(id);
        return department.orElse(null);
    }
}
