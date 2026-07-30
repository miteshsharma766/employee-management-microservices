package com.mitesh.employee_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mitesh.employee_service.dto.DepartmentResponse;
import com.mitesh.employee_service.dto.EmployeeRequest;
import com.mitesh.employee_service.dto.EmployeeResponse;
import com.mitesh.employee_service.entity.Employee;
import com.mitesh.employee_service.exception.ResourceNotFoundException;
import com.mitesh.employee_service.feign.DepartmentClient;
import com.mitesh.employee_service.repository.EmployeeRepository;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;
    private final DepartmentClient departmentClient;

    public EmployeeService(EmployeeRepository repository,DepartmentClient departmentClient) {
        this.repository = repository;
        this.departmentClient=departmentClient;
    }

    // Save
    public EmployeeResponse save(EmployeeRequest request) {
    	Employee employee = new Employee();
    	employee.setDepartmentId(request.getDepartmentId());
    	employee.setEmail(request.getEmail());
    	employee.setName(request.getName());
    	employee.setSalary(request.getSalary());
    	
    	Employee saved = repository.save(employee);
    	
    	return new EmployeeResponse(saved.getId(),saved.getName(),saved.getEmail(),null,saved.getSalary());
//        return repository.save(employee);
    }

    // Get All
    public List<EmployeeResponse> getAll() {
        return repository.findAll().stream().map(emp -> new EmployeeResponse(emp.getId(),emp.getName(),emp.getEmail(),null,emp.getSalary())).toList();  }

    // Get By Id
    public EmployeeResponse getById(Long id) {

        Employee employee = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee Not Found"));

        DepartmentResponse department =
                departmentClient.getDepartmentById(employee.getDepartmentId());
        
        System.out.println("Department = " + department.getDepartmentName());
        System.out.println("Location = " + department.getLocation());

        return new EmployeeResponse(
                employee.getId(),
                employee.getName(),
                employee.getEmail(),
                department,
                employee.getSalary()
                
        );
    }

    // Update
    public Employee update(Long id, Employee employee) {

        Employee existing = repository.findById(id).orElse(null);

        if (existing != null) {
            existing.setName(employee.getName());
            existing.setEmail(employee.getEmail());
            existing.setDepartmentId(employee.getDepartmentId());
            existing.setSalary(employee.getSalary());

            return repository.save(existing);
        }

        return null;
    }

    // Delete
    public String delete(Long id) {

        repository.deleteById(id);

        return "Employee Deleted Successfully";
    }
}