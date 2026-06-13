package com.srinivas.employee_service.Clients;

import com.srinivas.employee_service.dto.DeptDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="DEPARTMENT-SERVICE")
public interface DepartmentClient {

    @GetMapping("/department/get/{id}")
    DeptDto get(@PathVariable long id);
}
