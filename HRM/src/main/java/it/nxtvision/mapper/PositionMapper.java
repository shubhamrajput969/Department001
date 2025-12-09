package it.nxtvision.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import it.nxtvision.entity.Position;
import it.nxtvision.payload.request.PositionRequest;
import it.nxtvision.response.PositionResponse;

@Component
public class PositionMapper {
	
	 private final ModelMapper mapper;

		public PositionMapper(ModelMapper mapper) {
			super();
			this.mapper = mapper;
		}


		/**
	     * Converts DepartmentRequest DTO to DepartmentEntity.
	     * Used for create/update operations.
	     */
	    public Position toEntity(PositionRequest request) {
	        return mapper.map(request, Position.class);
	    }

	    
	    /**
	     * Converts DepartmentEntity to DepartmentResponse DTO.
	     * Used for returning clean API responses.
	     */
	    public PositionResponse toResponse(Position entity) {
	        return mapper.map(entity, PositionResponse.class);
	    }


}
