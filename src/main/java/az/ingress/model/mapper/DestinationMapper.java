package az.ingress.model.mapper;

import az.ingress.dao.entity.DestinationEntity;
import az.ingress.model.dto.request.DestinationRequest;
import az.ingress.model.dto.response.DestinationResponse;

public enum DestinationMapper {

    DESTINATION_MAPPER;

    public DestinationEntity toEntity(DestinationRequest request) {
        return DestinationEntity.builder()
                .location(request.getLocation())
                .description(request.getDescription())
                .visitDate(request.getVisitDate())
                .build();
    }

    public DestinationResponse toResponse(DestinationEntity entity) {
        return new DestinationResponse(
                entity.getId(),
                entity.getLocation(),
                entity.getDescription(),
                entity.getVisitDate()
        );
    }

}
