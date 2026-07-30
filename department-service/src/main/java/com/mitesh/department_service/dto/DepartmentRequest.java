package com.mitesh.department_service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class DepartmentRequest {
	
	@NotBlank(message = "Name is required")
    private String departmentName;

    @NotBlank(message = "departmentCode is required")
    private String departmentCode;

    @NotBlank(message = "location is required")
    private String  location;

    public DepartmentRequest() {
    }

	public String getDepartmentName() {
		return departmentName;
	}

	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}

	public String getDepartmentCode() {
		return departmentCode;
	}

	public void setDepartmentCode(String departmentCode) {
		this.departmentCode = departmentCode;
	}

	public String  getLocation() {
		return location;
	}

	public void setLocation(String  location) {
		this.location = location;
	}

    
}
