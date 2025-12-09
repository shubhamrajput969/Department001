package it.nxtvision.payload.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class PositionRequest {
	
	 @NotBlank(message = "Position name is required")
	    @Size(min = 2, max = 100, message = "Department name must be between 2 and 100 characters")
	    private String name;

	    @Size(max = 250, message = "Description can be up to 250 characters")
	    private String description; // optional

	    private boolean active = true; // default active


}
