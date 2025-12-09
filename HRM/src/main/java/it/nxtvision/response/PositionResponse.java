package it.nxtvision.response;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class PositionResponse {
	
	 private Long id;
	    private String name;
	    private String description;
	    private boolean active;
	    
	    private String createdBy;
	    private String updatedBy;
	    private LocalDateTime createdAt;
	    private LocalDateTime updatedAt;


}
