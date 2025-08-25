package az.ingress.model.mapper;

import az.ingress.dao.entity.PassportEntity;
import az.ingress.model.dto.request.PassportRequest;
import az.ingress.model.dto.response.PassportResponse;

public enum PassportMapper {
    PASSPORT_MAPPER;

    public PassportEntity toEntity(PassportRequest request) {
        return PassportEntity.builder()
                .passwordNumber(request.getPasswordNumber())
                .issueDate(request.getIssueDate())
                .expiryDate(request.getExpiryDate())
                .country(request.getCountry())
                .build();
    }

    public PassportResponse toResponse(PassportEntity entity) {
        return new PassportResponse(
                entity.getId(),
                entity.getPasswordNumber(),
                entity.getIssueDate(),
                entity.getExpiryDate(),
                entity.getCountry()
        );
    }
}
