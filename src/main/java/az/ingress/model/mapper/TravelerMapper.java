package az.ingress.model.mapper;

import az.ingress.dao.entity.TravelerEntity;
import az.ingress.model.dto.request.TravelerRequest;
import az.ingress.model.dto.response.TravelerResponse;

public enum TravelerMapper {
    TRAVELER_MAPPER;

    public TravelerEntity toEntity(TravelerRequest request) {
        return TravelerEntity.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .build();
    }

    public TravelerResponse toResponse(TravelerEntity entity) {
        return new TravelerResponse(
                entity.getId(),
                entity.getFirstName(),
                entity.getLastName(),
                entity.getEmail()
        );
    }
}
