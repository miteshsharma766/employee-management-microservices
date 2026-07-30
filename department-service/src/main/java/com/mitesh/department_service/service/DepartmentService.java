package com.mitesh.department_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mitesh.department_service.dto.DepartmentRequest;
import com.mitesh.department_service.dto.DepartmentResponse;
import com.mitesh.department_service.entity.Department;
import com.mitesh.department_service.exception.ResourceNotFoundException;
import com.mitesh.department_service.repository.DepartmentRepository;

@Service
public class DepartmentService {
	private final DepartmentRepository repository;

	public DepartmentService(DepartmentRepository repository) {
		this.repository = repository;
	}

	public DepartmentResponse saveDepartment(DepartmentRequest request) {
		Department department = new Department();
		department.setDepartmentName(request.getDepartmentName());
		department.setDepartmentCode(request.getDepartmentCode());
		department.setLocation(request.getLocation());

		Department saved = repository.save(department);
		return new DepartmentResponse(saved.getId(), saved.getDepartmentName(), saved.getDepartmentCode(),
				saved.getLocation());
	}

	// Get All
	public List<DepartmentResponse> getAllDepartments() {
		return repository.findAll().stream().map(emp -> new DepartmentResponse(emp.getId(), emp.getDepartmentName(),
				emp.getDepartmentCode(), emp.getLocation())).toList();
	}

	// Get By Id
	public Department getDepartmentById(Long id) {

		return repository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Department not found with id : " + id));
	}
	
	 // Update
    public Department updateDepartment(Long id, Department department) {

    	Department existing = repository.findById(id).orElse(null);

        if (existing != null) {
            existing.setDepartmentName(department.getDepartmentName());
            existing.setLocation(department.getLocation());
            existing.setDepartmentCode(department.getDepartmentCode());

            return repository.save(existing);
        }

        return null;
    }

    // Delete
    public String deleteDepartment(Long id) {

        repository.deleteById(id);

        return "Employee Deleted Successfully";
    }

}
