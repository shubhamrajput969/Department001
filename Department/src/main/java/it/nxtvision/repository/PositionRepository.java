package it.nxtvision.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import it.nxtvision.entity.PositionEntity;

public interface PositionRepository extends JpaRepository<PositionEntity, Long>{
	
	Optional<PositionEntity> findByName(String name);


}
