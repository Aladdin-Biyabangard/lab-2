package az.ingress.model.mapper;

import az.ingress.dao.entity.GuideEntity;
import az.ingress.model.dto.request.GuideRequest;
import az.ingress.model.dto.response.GuideResponse;

public enum GuideMapper {
    GUIDE_MAPPER;

    public GuideEntity toEntity(GuideRequest request) {
        return GuideEntity.builder()
                .name(request.getName())
                .email(request.getEmail())
                .phoneNumber(request.getPhoneNumber())
                .build();
    }

    public GuideResponse toResponse(GuideEntity entity) {
        return new GuideResponse(entity.getId(), entity.getName(), entity.getEmail(), entity.getPhoneNumber());
    }

}
