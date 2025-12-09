package it.nxtvision.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import it.nxtvision.entity.NoticeEntity;
import it.nxtvision.mapper.NoticeMapper;
import it.nxtvision.payload.request.NoticeRequest;
import it.nxtvision.repository.NoticeRepository;
import it.nxtvision.response.NoticeResponse;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NoticeServiceImpl implements NoticeService {

    private static final Logger log = LoggerFactory.getLogger(NoticeServiceImpl.class);

    private final NoticeRepository noticeRepository;
    private final NoticeMapper noticeMapper;

    // ──────────────── Create ────────────────
    @Override
    public NoticeResponse createNotice(NoticeRequest request) {
        log.info("Creating new notice: {}", request.getNoticeType());

        NoticeEntity entity = noticeMapper.toEntity(request);
        NoticeEntity saved = noticeRepository.save(entity);

        log.debug("Notice created with ID: {}", saved.getId());
        return noticeMapper.toResponse(saved);
    }

    // ──────────────── Update ────────────────
    @Override
    public NoticeResponse updateNotice(Long id, NoticeRequest request) {
        log.info("Updating notice with ID: {}", id);

        Optional<NoticeEntity> optional = noticeRepository.findById(id);
        if (optional.isEmpty()) {
            log.error("Notice with ID {} not found", id);
            throw new RuntimeException("Notice not found with id: " + id);
        }

        NoticeEntity entity = optional.get();
        entity.setNoticeType(request.getNoticeType());
        entity.setDescription(request.getDescription());
        entity.setNoticeDate(request.getNoticeDate());
        entity.setNoticeBy(request.getNoticeBy());
        entity.setUpdatedBy(request.getCreatedBy());

        NoticeEntity updated = noticeRepository.save(entity);
        log.debug("Notice updated: {}", updated.getId());

        return noticeMapper.toResponse(updated);
    }

    // ──────────────── Delete ────────────────
    @Override
    public void deleteNotice(Long id) {
        log.warn("Deleting notice with ID: {}", id);
        if (!noticeRepository.existsById(id)) {
            log.error("Notice with ID {} not found for deletion", id);
            throw new RuntimeException("Notice not found with id: " + id);
        }
        noticeRepository.deleteById(id);
        log.info("Notice deleted successfully: {}", id);
    }

    // ──────────────── Get by ID ────────────────
    @Override
    public NoticeResponse getNoticeById(Long id) {
        log.info("Fetching notice with ID: {}", id);
        NoticeEntity entity = noticeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notice not found with id: " + id));
        return noticeMapper.toResponse(entity);
    }

    // ──────────────── Get all ────────────────
    @Override
    public List<NoticeResponse> getAllNotices() {
        log.info("Fetching all notices");
        return noticeRepository.findAll()
                .stream()
                .map(noticeMapper::toResponse)
                .collect(Collectors.toList());
    }

    // ──────────────── Search ────────────────
    @Override
    public List<NoticeResponse> searchNotices(String keyword) {
        log.info("Searching notices with keyword: {}", keyword);
        return noticeRepository.findByDescriptionContainingIgnoreCase(keyword)
                .stream()
                .map(noticeMapper::toResponse)
                .collect(Collectors.toList());
    }
}