package it.nxtvision.payload.response;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class PositionResponse {
	
	private Long id;
    private String name;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
