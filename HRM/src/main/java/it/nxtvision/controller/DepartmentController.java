package it.nxtvision.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import it.nxtvision.payload.request.DepartmentRequest;
import it.nxtvision.response.DepartmentResponse;
import it.nxtvision.service.DepartmentServiceImp;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/departments")
@CrossOrigin(origins = "http://localhost:3000")
public class DepartmentController {
	
	private static final Logger logger = LoggerFactory.getLogger(DepartmentController.class);

    private final DepartmentServiceImp departmentService;

    public DepartmentController(DepartmentServiceImp departmentService) {
        this.departmentService = departmentService;
    }

    // ✅ Create Department
    @PostMapping
    public ResponseEntity<DepartmentResponse> createDepartment(
            @Valid @RequestBody DepartmentRequest departmentRequest) {
        DepartmentResponse response = departmentService.createDepartment(departmentRequest);
        return ResponseEntity.ok(response);
    }


    // ✅ Get Department by ID
    @GetMapping("/{id}")
    public ResponseEntity<DepartmentResponse> getDepartmentById(@PathVariable Long id) {

        logger.info("API Call: Get Department By ID - {}", id);
        DepartmentResponse response = departmentService.getDepartmentById(id);

        return ResponseEntity.ok(response);
    }

    // ✅ Get All Departments
    @GetMapping
    public ResponseEntity<List<DepartmentResponse>> getAllDepartments() {

        logger.info("API Call: Get All Departments");
        List<DepartmentResponse> responses = departmentService.getAllDepartments();

        return ResponseEntity.ok(responses);
    }

    // ✅ Update Department
    @PutMapping("/{id}")
    public ResponseEntity<DepartmentResponse> updateDepartment(
            @PathVariable Long id,
            @Valid @RequestBody DepartmentRequest departmentRequest) {

        logger.info("API Call: Update Department - {}", id);
        DepartmentResponse response = departmentService.updateDepartment(id, departmentRequest);

        return ResponseEntity.ok(response);
    }

    // ✅ Delete Department
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDepartment(@PathVariable Long id) {

        logger.info("API Call: Delete Department - {}", id);
        departmentService.deleteDepartment(id);

        return ResponseEntity.ok("Department deleted successfully with id: " + id);
    }
    
   

}
