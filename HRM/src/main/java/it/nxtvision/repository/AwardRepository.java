package it.nxtvision.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import it.nxtvision.entity.AwardEntity;

public interface AwardRepository extends JpaRepository<AwardEntity, Long>{
	
	 // Find by employee name
    List<AwardEntity> findByEmployeeName(String employeeName);

    // Find by award name
    List<AwardEntity> findByAwardName(String awardName);

    // Find all awards given by someone
    List<AwardEntity> findByAwardBy(String awardBy);

}
