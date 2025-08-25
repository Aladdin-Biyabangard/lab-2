package az.ingress.service.abstraction;

import az.ingress.dao.entity.TravelerEntity;
import az.ingress.model.dto.page.CustomPage;
import az.ingress.model.dto.page.CustomPageRequest;
import az.ingress.model.dto.request.TravelerRequest;
import az.ingress.model.dto.response.TourResponse;
import az.ingress.model.dto.response.TravelerResponse;

public interface TravelerService {

    void createTraveler(TravelerRequest request);

    TravelerResponse getTraveler(Long id);

    CustomPage<TravelerResponse> getTravelersByTour(Long tourId, CustomPageRequest pageRequest);

    CustomPage<TourResponse> getToursByTraveler(Long travelerId, CustomPageRequest pageRequest);

    TravelerEntity fetchTravelerIfExists(Long id);
}
