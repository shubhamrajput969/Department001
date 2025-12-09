package it.nxtvision.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;
import it.nxtvision.entity.DepartmentEntity;
import it.nxtvision.payload.request.DepartmentRequest;
import it.nxtvision.response.DepartmentResponse;

@Component
public class DepartmentMapper {

    private final ModelMapper mapper;

    public DepartmentMapper(ModelMapper mapper) {
        this.mapper = mapper;
    }

    public DepartmentEntity toEntity(DepartmentRequest request) {
        DepartmentEntity entity = mapper.map(request, DepartmentEntity.class);

        // ✅ Default true if radio disabled/not selected
        if (entity.getIsActive() == null) {
            entity.setIsActive(true);
        }

        return entity;
    }

    public DepartmentResponse toResponse(DepartmentEntity entity) {
        return mapper.map(entity, DepartmentResponse.class);
    }
}
