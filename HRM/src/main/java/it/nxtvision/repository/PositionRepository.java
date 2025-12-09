package it.nxtvision.repository;


import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import it.nxtvision.entity.Position;

public interface PositionRepository extends JpaRepository<Position, Long>{
	
     Optional<Position> findByName(String name);
    
    @Query("""
            SELECT p FROM Position p
            WHERE (:name IS NULL OR LOWER(p.name) LIKE LOWER(CONCAT('%', :name, '%')))
              AND (:active IS NULL OR p.active = :active)
        """)
        Page<Position> findByFilters(
                @Param("name") String name,
                @Param("active") Boolean active,
                Pageable pageable);


}
