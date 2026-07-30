package com.mitesh.department_service.dto;

public class DepartmentResponse {
	private Long id;
	private String departmentName;
	private String departmentCode;
	private String location;
	
	public DepartmentResponse() {
		
	}
	public DepartmentResponse(Long id,String departmentName,String departmentCode,String location) {
		this.id=id;
		this.departmentName=departmentName;
		this.departmentCode=departmentCode;
		this.location=location;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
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
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	

}
