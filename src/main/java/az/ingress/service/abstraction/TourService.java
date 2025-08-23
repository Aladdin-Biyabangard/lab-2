package az.ingress.service.abstraction;

import az.ingress.model.DestinationRequest;
import az.ingress.model.TourRequest;

public interface TourService {

    void createTour(TourRequest request);

    void addDestinationToTour(Long tourId, DestinationRequest request);

    void assignGuideToTour(Long tourId, Long guideId);
}
