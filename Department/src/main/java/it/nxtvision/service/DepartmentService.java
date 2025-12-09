package it.nxtvision.service;

import java.util.List;

import it.nxtvision.payload.request.DepartmentRequest;
import it.nxtvision.payload.response.DepartmentResponse;

public interface DepartmentService {
	
    DepartmentResponse createDepartment(DepartmentRequest departmentRequest);
	
	DepartmentResponse getDepartmentById(Long departmentId);
	
	List<DepartmentResponse>getAllDepartments();
	
	DepartmentResponse updateDepartment(Long departmentId, DepartmentRequest departmentRequest);
	
	DepartmentResponse deleteDepartment(Long departmentId);


}
