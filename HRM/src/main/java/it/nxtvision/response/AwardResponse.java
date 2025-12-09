package it.nxtvision.response;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AwardResponse {
	
	private Long id;
	private String awardName;
	private String awardDescription;
	private String giftItem;
	private String date;
	private String employeeName;
	private String awardBy;
	
	private String createdBy;
	private String updatedBy;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;


}
