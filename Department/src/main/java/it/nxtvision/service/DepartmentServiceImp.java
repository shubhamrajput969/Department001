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
import it.nxtvision.payload.request.DepartmentRequest;
import it.nxtvision.payload.response.DepartmentResponse;
import it.nxtvision.repository.DepartmentRepository;

@Service
public class DepartmentServiceImp implements DepartmentService{

private static final Logger logger = LoggerFactory.getLogger(DepartmentServiceImp.class);
	
	public final DepartmentRepository departmentRepository;
	public final DepartmentMapper departmentMapper;

	public DepartmentServiceImp(DepartmentRepository departRepository, DepartmentMapper departmentMapper) {
		super();
		this.departmentRepository = departRepository;
		this.departmentMapper = departmentMapper;
	}

       @Override
	    public DepartmentResponse createDepartment(DepartmentRequest departmentRequest) {
    	logger.info("Department payload received: {}", departmentRequest);
		logger.info("Creating department: s{}", departmentRequest.getName());

		departmentRepository.findByName(departmentRequest.getName()).ifPresent(existing -> {
			throw new DepartmentAlreadyExistsException(AppConstants.ERROR_DEPARTMENT_ALREADY_FOUND + departmentRequest.getName());
		});

		DepartmentEntity entity = departmentMapper.toEntity(departmentRequest);
		

		DepartmentEntity saved = departmentRepository.save(entity);
		logger.info("user created with ID: {}", saved.getId());
		return departmentMapper.toResponse(saved);
        }
    
		@Override
		public DepartmentResponse getDepartmentById(Long departmentId) {
			logger.info("Fetching department with id:" + departmentId);
			
    	DepartmentEntity department = departmentRepository.findById(departmentId).orElseThrow(()-> 
			new RuntimeException("Department not found with id:" + departmentId));
			
			return departmentMapper.toResponse(department);
		}
		
		@Override
		public List<DepartmentResponse>getAllDepartments(){
			logger.info("Fetching all Departments..");
			List<DepartmentEntity> departments = departmentRepository.findAll();
			return departments.stream()
					.map(departmentMapper::toResponse)
					.collect(Collectors.toList());
		}
		
		// UPDATE
	    @Override
	    public DepartmentResponse updateDepartment(Long departmentId, DepartmentRequest departmentRequest) {
	        logger.info("Updating department with id: {}", departmentId);

	        DepartmentEntity department = departmentRepository.findById(departmentId)
	                .orElseThrow(() -> new RuntimeException("Department not found with id: " + departmentId));

	        department.setName(departmentRequest.getName());
	        //department.setDescription(departmentRequest.getDescription());

	        DepartmentEntity updated = departmentRepository.save(department);

	        return departmentMapper.toResponse(updated);
	    }

	    // DELETE
	    @Override
	    public DepartmentResponse deleteDepartment(Long departmentId) {
	        DepartmentEntity department = departmentRepository.findById(departmentId)
	                .orElseThrow(() -> new RuntimeException("Department not found with id: " + departmentId));

	        departmentRepository.delete(department);

	        return departmentMapper.toResponse(department); 
	    }
		// TODO Auto-generated method stub


}
