package it.nxtvision.payload.request;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AwardRequest {
	
	@NotBlank(message = "award name is required")
    private String awardName;

    @NotBlank(message = "award description is required")
    private String awardDescription;
    
    @NotBlank(message = "gift item is required")
    private String giftItem;

    @NotNull(message = "date is required")
    private LocalDate date;

    @NotBlank(message = "employee name is required")
    private String employeeName;
    
    @NotBlank(message = "award by is required")
    private String awardBy;

    private String createdBy; 

}
