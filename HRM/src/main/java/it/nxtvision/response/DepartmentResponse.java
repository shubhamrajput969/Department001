package it.nxtvision.response;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DepartmentResponse {
	
	private Long id;
    private String name;
    private Boolean isActive; 
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
