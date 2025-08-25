package az.ingress.model.mapper;

import az.ingress.dao.entity.TourEntity;
import az.ingress.model.dto.request.TourRequest;
import az.ingress.model.dto.response.TourResponse;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public enum TourMapper {
    TOUR_MAPPER;

    public TourResponse tourResponse(TourEntity entity) {
        log.info("ActionLog.tourResponse.STARTED");
        return new TourResponse(
                entity.getId(),
                entity.getName(),
                entity.getDescription(),
                entity.getPrice(),
                entity.getStartDate(),
                entity.getEndDate()
        );
    }

    public TourEntity tourEntity(TourRequest request) {
        log.info("ActionLog.tourEntity.STARTED");
        return TourEntity.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .build();
    }
}
