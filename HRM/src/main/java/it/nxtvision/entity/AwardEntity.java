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
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Award_name")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AwardEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	private Long id;
	
	@Column(name = "award_name", nullable = false)
	private String awardName;
	
	@Column(name = "award_description", length = 500)
	private String awardDescription;
	
	@Column(name = "gift_item")
	private String giftItem;
	
	@Column(name = "date")
	private String date;
	
	@Column(name = "employee_name", nullable = false)
	private String employeeName;
	
	@Column(name = "award_by")
	private String awardBy;
	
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