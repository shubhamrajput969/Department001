package it.nxtvision.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import it.nxtvision.entity.NoticeEntity;

public interface NoticeRepository extends JpaRepository<NoticeEntity, Long>{
	
	 // Find notices by type (e.g. "Policy", "Meeting", etc.)
    List<NoticeEntity> findByNoticeTypeContainingIgnoreCase(String noticeType);

    // Find notices by who created them (e.g. "Admin", "HR")
    List<NoticeEntity> findByNoticeByContainingIgnoreCase(String noticeBy);

    // Search in description text
    List<NoticeEntity> findByDescriptionContainingIgnoreCase(String keyword);

    // Find notices within a date range
    List<NoticeEntity> findByNoticeDateBetween(java.time.LocalDate startDate, java.time.LocalDate endDate);

}

