package it.nxtvision.service;

import java.util.List;

import it.nxtvision.payload.request.NoticeRequest;
import it.nxtvision.response.NoticeResponse;

public interface NoticeService {
	
	NoticeResponse createNotice(NoticeRequest request);

    NoticeResponse updateNotice(Long id, NoticeRequest request);

    void deleteNotice(Long id);

    NoticeResponse getNoticeById(Long id);

    List<NoticeResponse> getAllNotices();

    List<NoticeResponse> searchNotices(String keyword);

}
