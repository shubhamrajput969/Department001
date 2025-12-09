package it.nxtvision.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import it.nxtvision.entity.DepartmentEntity;

public interface DepartmentRepository extends JpaRepository<DepartmentEntity, Long>{
	
	Optional<DepartmentEntity> findByName(String name);


}
