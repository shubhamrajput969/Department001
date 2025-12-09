package it.nxtvision.service;

import java.util.List;

import it.nxtvision.payload.request.PositionRequest;
import it.nxtvision.payload.response.PositionResponse;

public interface PositionService {
	
	PositionResponse createPosition(PositionRequest positionRequest);
		
	PositionResponse getPositionById(Long positionId);
		
		List<PositionResponse>getAllPositions();
		
		PositionResponse updatePosition(Long positionId, PositionRequest positionRequest);
		
		PositionResponse deletePosition(Long positionId);

}
