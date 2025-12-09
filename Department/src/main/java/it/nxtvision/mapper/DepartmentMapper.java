package it.nxtvision.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import it.nxtvision.entity.DepartmentEntity;
import it.nxtvision.payload.request.DepartmentRequest;
import it.nxtvision.payload.response.DepartmentResponse;

@Component
public class DepartmentMapper {
	
private final ModelMapper mapper;
	
	public DepartmentMapper(ModelMapper mapper) {
		super();
		this.mapper = mapper;
	}

	public DepartmentEntity toEntity(DepartmentRequest request) {
		return mapper.map(request, DepartmentEntity.class);
	}
	
	public DepartmentResponse toResponse(DepartmentEntity entity) {
		return mapper.map(entity, DepartmentResponse.class);
	}



	
}
