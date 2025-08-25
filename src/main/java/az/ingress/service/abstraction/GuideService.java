package az.ingress.service.abstraction;

import az.ingress.dao.entity.GuideEntity;
import az.ingress.model.dto.page.CustomPage;
import az.ingress.model.dto.page.CustomPageRequest;
import az.ingress.model.dto.request.GuideRequest;
import az.ingress.model.dto.response.GuideResponse;

import java.util.Date;

public interface GuideService {

    void createGuide(GuideRequest request);

    CustomPage<GuideResponse> getAvailableGuides(Date startDate, Date endDate, CustomPageRequest pageRequest);

    GuideResponse getGuideById(Long id);

    GuideEntity fetchGuideById(Long id);
}
