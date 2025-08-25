package az.ingress.service.abstraction;

import az.ingress.dao.entity.DestinationEntity;
import az.ingress.model.dto.page.CustomPage;
import az.ingress.model.dto.page.CustomPageRequest;
import az.ingress.model.dto.request.DestinationRequest;
import az.ingress.model.dto.response.DestinationResponse;

public interface DestinationService {

    void createDestination(DestinationRequest request);

    CustomPage<DestinationResponse> getDestinationsByTour(Long tourId, CustomPageRequest pageRequest);

    DestinationResponse getDestination(Long id);

    DestinationEntity fetchDestinationIfExists(Long id);
}
