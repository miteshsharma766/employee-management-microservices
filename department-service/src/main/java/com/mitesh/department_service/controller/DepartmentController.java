package com.mitesh.department_service.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mitesh.department_service.dto.DepartmentRequest;
import com.mitesh.department_service.dto.DepartmentResponse;
import com.mitesh.department_service.entity.Department;
import com.mitesh.department_service.service.DepartmentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentService service;

    public DepartmentController(DepartmentService service) {
        this.service = service;
    }
    
    @PostMapping
    public DepartmentResponse save(@Valid @RequestBody DepartmentRequest request) {
        return service.saveDepartment(request);
    }

    @GetMapping
    public List<DepartmentResponse> getAll() {
        return service.getAllDepartments();
    }

    @GetMapping("/{id}")
    public Department getById(@PathVariable Long id) {
        return service.getDepartmentById(id);
    }

    @PutMapping("/{id}")
    public Department update(@PathVariable Long id,
                           @RequestBody Department department) {

        return service.updateDepartment(id, department);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {

        return service.deleteDepartment(id);
    }

}