=====Entity=====
package it.nxtvision.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Department_Table")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DepartmentEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	private Long id;
	
	@Column(nullable = false)
	private String name; 
	
	@Column(nullable = false)
    private Boolean status = true;
	
	@CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
==========================================================
=======Repository=====
package it.nxtvision.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import it.nxtvision.entity.DepartmentEntity;

public interface DepartmentRepository extends JpaRepository<DepartmentEntity, Long>{
	
	Optional<DepartmentEntity> findByName(String name);

}
=================================================================
=======Request======
package it.nxtvision.payload.Request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class DepartmentRequest {
	
	@NotBlank(message = "Department name cannot be empty")
    @Size(min = 2, max = 100, message = "Name must be between 2 to 100 characters")
    private String name;

    @NotNull(message = "Status cannot be null")
    private Boolean status;

}
==============================================================
========Response=======
package it.nxtvision.payload.response;

import java.time.LocalDateTime;
import lombok.Data;

@Data
public class DepartmentResponse {
	
	 private Long id;
	    private String name;
	    private Boolean status;
	    private LocalDateTime createdAt;
	    private LocalDateTime updatedAt;

}
==================================================================
========ModelMapper======
package it.nxtvision.config;

import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MapperConfig {
	
	@Bean
	public ModelMapper modelMapper() {
		ModelMapper modelMapper = new ModelMapper();
		modelMapper.getConfiguration()
		.setMatchingStrategy(MatchingStrategies.STRICT);
		return modelMapper;
	}



}
=============================================================
============Mapper========
package it.nxtvision.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import it.nxtvision.entity.DepartmentEntity;
import it.nxtvision.payload.Request.DepartmentRequest;
import it.nxtvision.payload.response.DepartmentResponse;

@Component
public class DepartmentMapper {
	
	 @Autowired
	    private ModelMapper modelMapper;

	    // Request → Entity
	    public DepartmentEntity toEntity(DepartmentRequest request) {
	        return modelMapper.map(request, DepartmentEntity.class);
	    }

	    // Entity → Response
	    public DepartmentResponse toResponse(DepartmentEntity entity) {
	        return modelMapper.map(entity, DepartmentResponse.class);
	    }


}
=============================================================
==============AppConstrants===

package it.nxtvision.constrants;

public class AppConstants {
	
public static final String ERROR_DEPARTMENT_ALREADY_FOUND = "Department already exists with email: ";
    
	public static final String ERROR_POSITION_ALREADY_FOUND = "Position already exists with email: ";
        
    public static final String DEPARTMENT_NOT_FOUND_BY_ID = "Department not found: ";
    
    public static final String POSITION_NOT_FOUND_BY_ID = "Position not found: ";
    
    public static final String ERROR_VALIDATION_FAILED = "Validation Failed";
    
    public static final String ERROR_INTERNAL_SERVER = "Internal Server Error";


	public AppConstants() {
		// TODO Auto-generated constructor stub
	}



}
==============================================================
=========Exception=======
package it.nxtvision.exception;

public class DepartmentAlreadyExistsException extends RuntimeException{

	public DepartmentAlreadyExistsException(String message) {
		super(message);
	}
	
	

}
============================================================
===========Service=======
package it.nxtvision.service;

import java.util.List;

import it.nxtvision.payload.Request.DepartmentRequest;
import it.nxtvision.payload.response.DepartmentResponse;

public interface DepartmentService {
	
DepartmentResponse createDepartment(DepartmentRequest departmentRequest);
	
	DepartmentResponse getDepartmentById(Long departmentId);
	
	List<DepartmentResponse>getAllDepartments();
	
	DepartmentResponse updateDepartment(Long departmentId, DepartmentRequest departmentRequest);
	
	DepartmentResponse deleteDepartment(Long departmentId);





}
================================
package it.nxtvision.service;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import it.nxtvision.constrants.AppConstants;
import it.nxtvision.entity.DepartmentEntity;
import it.nxtvision.exception.DepartmentAlreadyExistsException;
import it.nxtvision.mapper.DepartmentMapper;
import it.nxtvision.payload.Request.DepartmentRequest;
import it.nxtvision.payload.response.DepartmentResponse;
import it.nxtvision.repository.DepartmentRepository;

@Service
public class DepartmentServiceImp implements DepartmentService{

	private static final Logger logger = LoggerFactory.getLogger(DepartmentServiceImp.class);

    public final DepartmentRepository departmentRepository;
    public final DepartmentMapper departmentMapper;

    public DepartmentServiceImp(DepartmentRepository departmentRepository, DepartmentMapper departmentMapper) {
        this.departmentRepository = departmentRepository;
        this.departmentMapper = departmentMapper;
    }

    @Override
    public DepartmentResponse createDepartment(DepartmentRequest departmentRequest) {

        logger.info("Department payload received: {}", departmentRequest);

        departmentRepository.findByName(departmentRequest.getName()).ifPresent(existing -> {
            throw new DepartmentAlreadyExistsException(
                    AppConstants.ERROR_DEPARTMENT_ALREADY_FOUND + departmentRequest.getName()
            );
        });

        // MAP request → entity
        DepartmentEntity entity = departmentMapper.toEntity(departmentRequest);

        // ★ FIX: Status must be set manually
        entity.setStatus(departmentRequest.getStatus());

        // SAVE
        DepartmentEntity saved = departmentRepository.save(entity);

        logger.info("Department created with ID: {}", saved.getId());

        return departmentMapper.toResponse(saved);
    }

    @Override
    public DepartmentResponse getDepartmentById(Long departmentId) {
        logger.info("Fetching department with id: {}", departmentId);

        DepartmentEntity department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + departmentId));

        return departmentMapper.toResponse(department);
    }

    @Override
    public List<DepartmentResponse> getAllDepartments() {
        logger.info("Fetching all Departments...");

        return departmentRepository.findAll()
                .stream()
                .map(departmentMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public DepartmentResponse updateDepartment(Long departmentId, DepartmentRequest departmentRequest) {

        logger.info("Updating department with id: {}", departmentId);

        DepartmentEntity department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + departmentId));

        department.setName(departmentRequest.getName());
        department.setStatus(departmentRequest.getStatus()); // ★ FIX

        DepartmentEntity updated = departmentRepository.save(department);

        return departmentMapper.toResponse(updated);
    }

    @Override
    public DepartmentResponse deleteDepartment(Long departmentId) {

        DepartmentEntity department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + departmentId));

        departmentRepository.delete(department);

        return departmentMapper.toResponse(department);
    }
}
=========================================================
========Controller=====
package it.nxtvision.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import it.nxtvision.payload.Request.DepartmentRequest;
import it.nxtvision.payload.response.DepartmentResponse;
import it.nxtvision.service.DepartmentServiceImp;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/departments")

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
================================================