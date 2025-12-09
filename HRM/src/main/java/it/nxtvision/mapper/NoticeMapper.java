package it.nxtvision.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import it.nxtvision.entity.NoticeEntity;
import it.nxtvision.payload.request.NoticeRequest;
import it.nxtvision.response.NoticeResponse;

@Component
public class NoticeMapper {
	
	private final ModelMapper mapper;

	
	public NoticeMapper(ModelMapper mapper) {
		super();
		this.mapper = mapper;
	}


	/**
     * Converts DepartmentRequest DTO to DepartmentEntity.
     * Used for create/update operations.
     */
    public NoticeEntity toEntity(NoticeRequest request) {
        return mapper.map(request, NoticeEntity.class);
    }

    
    /**
     * Converts DepartmentEntity to DepartmentResponse DTO.
     * Used for returning clean API responses.
     */
    public NoticeResponse toResponse(NoticeEntity entity) {
        return mapper.map(entity, NoticeResponse.class);
    }



}
