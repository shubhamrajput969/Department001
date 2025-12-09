package it.nxtvision.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NoticeResponse {

    private Long id;                  // Unique ID (from NoticeEntity)
    private String noticeType;        // Type of notice
    private String description;       // Description / message
    private LocalDate noticeDate;     // Date of notice
    private String noticeBy;          // Who issued it

    // ──────────────── Audit Info ────────────────
    private String createdBy;
    private String updatedBy;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
