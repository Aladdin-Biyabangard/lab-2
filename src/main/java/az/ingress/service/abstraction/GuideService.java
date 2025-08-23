package az.ingress.service.abstraction;

import az.ingress.dao.entity.GuideEntity;
import az.ingress.model.GuideRequest;
import az.ingress.model.GuideResponse;

public interface GuideService {

    void createGuide(GuideRequest request);

    GuideResponse getGuideById(Long id);

    GuideEntity fetchGuideById(Long id);
}
