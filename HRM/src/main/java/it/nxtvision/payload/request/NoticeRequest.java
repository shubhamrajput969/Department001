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
public class NoticeRequest {

    @NotBlank(message = "Notice type is required")
    private String noticeType;

    @NotBlank(message = "Description is required")
    private String description;

    @NotNull(message = "Notice date is required")
    private LocalDate noticeDate;

    @NotBlank(message = "Notice by is required")
    private String noticeBy;

    private String createdBy; 
}
