package it.nxtvision.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import it.nxtvision.entity.PositionEntity;
import it.nxtvision.payload.request.PositionRequest;
import it.nxtvision.payload.response.PositionResponse;

@Component
public class PositionMapper {
	
private final ModelMapper mapper;
	
	public PositionMapper(ModelMapper mapper) {
		super();
		this.mapper = mapper;
	}

	public PositionEntity toEntity(PositionRequest request) {
		return mapper.map(request, PositionEntity.class);
	}
	
	public PositionResponse toResponse(PositionEntity entity) {
		return mapper.map(entity, PositionResponse.class);
	}



}
