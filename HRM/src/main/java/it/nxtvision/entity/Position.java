package it.nxtvision.entity;

import java.time.LocalDateTime;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "position")
public class Position {

	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    // ──────────────── Core Fields ────────────────
	    @Column(nullable = false, unique = true, length = 100)
	    private String name;

	    @Column(length = 250)
	    private String description;

	    // ──────────────── Status ────────────────
	    @Builder.Default
	    private boolean active = true;

	    // ──────────────── Audit Fields ────────────────
	    private String createdBy;
	    private String updatedBy;
	    private LocalDateTime createdAt;
	    private LocalDateTime updatedAt;

	    

	    // ──────────────── Lifecycle Hooks ────────────────
	    @PrePersist
	    protected void onCreate() {
	        createdAt = LocalDateTime.now();
	        updatedAt = LocalDateTime.now();
	    }

	    @PreUpdate
	    protected void onUpdate() {
	        updatedAt = LocalDateTime.now();
	    }



}
