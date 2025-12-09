package it.nxtvision.service;

import org.springframework.data.domain.Page;

import it.nxtvision.payload.request.PositionRequest;
import it.nxtvision.response.PositionResponse;

public interface PositionService {
	

	
	PositionResponse createPosition(PositionRequest positionRequest);

	boolean deletePosition(Long id);

	PositionResponse updatePosition(Long id, PositionRequest positionRequest);

	PositionResponse getPositionById(Long id);
	
	Page<PositionResponse> getPositions(String name, Boolean active, int page, int size);



}
