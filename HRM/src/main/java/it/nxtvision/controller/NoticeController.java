package it.nxtvision.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import it.nxtvision.payload.request.NoticeRequest;
import it.nxtvision.response.NoticeResponse;
import it.nxtvision.service.NoticeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/notices")
@RequiredArgsConstructor
@Validated
public class NoticeController {

    private static final Logger log = LoggerFactory.getLogger(NoticeController.class);

    private final NoticeService noticeService;

    // ──────────────── CREATE ────────────────
    @PostMapping
    public ResponseEntity<NoticeResponse> createNotice(@Valid @RequestBody NoticeRequest request) {
        log.info("Received request to create notice: {}", request.getNoticeType());
        NoticeResponse response = noticeService.createNotice(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // ──────────────── UPDATE ────────────────
    @PutMapping("/{id}")
    public ResponseEntity<NoticeResponse> updateNotice(
            @PathVariable Long id,
            @Valid @RequestBody NoticeRequest request) {

        log.info("Received request to update notice with ID: {}", id);
        NoticeResponse response = noticeService.updateNotice(id, request);
        return ResponseEntity.ok(response);
    }

    // ──────────────── DELETE ────────────────
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNotice(@PathVariable Long id) {
        log.warn("Received request to delete notice with ID: {}", id);
        noticeService.deleteNotice(id);
        return ResponseEntity.noContent().build();
    }

    // ──────────────── GET BY ID ────────────────
    @GetMapping("/{id}")
    public ResponseEntity<NoticeResponse> getNoticeById(@PathVariable Long id) {
        log.info("Fetching notice with ID: {}", id);
        NoticeResponse response = noticeService.getNoticeById(id);
        return ResponseEntity.ok(response);
    }

    // ──────────────── GET ALL ────────────────
    @GetMapping
    public ResponseEntity<List<NoticeResponse>> getAllNotices() {
        log.info("Fetching all notices");
        List<NoticeResponse> responseList = noticeService.getAllNotices();
        return ResponseEntity.ok(responseList);
    }

    // ──────────────── SEARCH ────────────────
    @GetMapping("/search")
    public ResponseEntity<List<NoticeResponse>> searchNotices(@RequestParam String keyword) {
        log.info("Searching notices with keyword: {}", keyword);
        List<NoticeResponse> responseList = noticeService.searchNotices(keyword);
        return ResponseEntity.ok(responseList);
    }
}