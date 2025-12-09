package it.nxtvision.service;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.nxtvision.entity.DepartmentEntity;
import it.nxtvision.mapper.DepartmentMapper;
import it.nxtvision.payload.request.DepartmentRequest;
import it.nxtvision.repository.DepartmentRepository;
import it.nxtvision.response.DepartmentResponse;

@Service
public class DepartmentServiceImp implements DepartmentService {

    private static final Logger logger = LoggerFactory.getLogger(DepartmentServiceImp.class);

    private final DepartmentRepository departmentRepository;
    private final DepartmentMapper departmentMapper;

    @Autowired
    public DepartmentServiceImp(DepartmentRepository departmentRepository, DepartmentMapper departmentMapper) {
        this.departmentRepository = departmentRepository;
        this.departmentMapper = departmentMapper;
    }

    @Override
    public DepartmentResponse createDepartment(DepartmentRequest req) {
        logger.info("Department payload received: {}", req);

        // ✅ Check duplicate by name
        return departmentRepository.findByName(req.getName())
                .map(existing -> {
                    // ✅ If exists → Update status only
                    existing.setIsActive(req.getIsActive() != null ? req.getIsActive() : existing.getIsActive());
                    DepartmentEntity updated = departmentRepository.save(existing);
                    logger.info("Department updated instead of creating new. ID: {}", updated.getId());
                    return departmentMapper.toResponse(updated);
                })
                .orElseGet(() -> {
                    // ✅ If not exists → Create new
                    DepartmentEntity dept = departmentMapper.toEntity(req);
                    
                    if (dept.getIsActive() == null) {
                        dept.setIsActive(true);
                    }

                    DepartmentEntity saved = departmentRepository.save(dept);
                    logger.info("Department created with ID: {}", saved.getId());
                    return departmentMapper.toResponse(saved);
                });
    }

    @Override
    public DepartmentResponse getDepartmentById(Long id) {
        DepartmentEntity department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found ID: " + id));

        return departmentMapper.toResponse(department);
    }

    @Override
    public List<DepartmentResponse> getAllDepartments() {
        return departmentRepository.findAll()
                .stream()
                .map(departmentMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public DepartmentResponse updateDepartment(Long id, DepartmentRequest req) {
        DepartmentEntity dept = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found ID: " + id));

        dept.setName(req.getName());
        dept.setIsActive(req.getIsActive());

        DepartmentEntity updated = departmentRepository.save(dept);

        return departmentMapper.toResponse(updated);
    }

    @Override
    public DepartmentResponse deleteDepartment(Long id) {
        DepartmentEntity dept = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found ID: " + id));

        departmentRepository.delete(dept);
        return departmentMapper.toResponse(dept);
    }
}
