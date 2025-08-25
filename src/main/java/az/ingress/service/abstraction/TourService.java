package az.ingress.service.abstraction;

import az.ingress.dao.entity.TourEntity;
import az.ingress.model.dto.page.CustomPage;
import az.ingress.model.dto.page.CustomPageRequest;
import az.ingress.model.dto.request.TourRequest;
import az.ingress.model.dto.response.GuideResponse;
import az.ingress.model.dto.response.TourResponse;


public interface TourService {

    void createTour(TourRequest request);

    TourResponse getTour(Long id);

    TourEntity fetchTourIfExists(Long id);

    CustomPage<GuideResponse> getGuidesWithPassportByTour(Long tourId, CustomPageRequest pageRequest);

    void addTravelerToTour(Long tourId, Long travelerId);

    void assignGuideToTour(Long tourId, Long guideId);
}
