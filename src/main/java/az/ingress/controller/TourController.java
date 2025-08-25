package az.ingress.controller;

import az.ingress.model.dto.page.CustomPage;
import az.ingress.model.dto.page.CustomPageRequest;
import az.ingress.model.dto.request.TourRequest;
import az.ingress.model.dto.response.GuideResponse;
import az.ingress.model.dto.response.TourResponse;
import az.ingress.service.abstraction.TourService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequestMapping("/api/v1/tours")
@RequiredArgsConstructor
public class TourController {

    private final TourService tourService;

    @PostMapping
    @ResponseStatus(CREATED)
    public void createTour(@RequestBody TourRequest request) {
        tourService.createTour(request);
    }

    @GetMapping("/{id}")
    public TourResponse getTour(@PathVariable Long id) {
        return tourService.getTour(id);
    }

    @PostMapping("/{tourId}/guides/{guideId}")
    public void assignGuideToTour(@PathVariable Long tourId,
                                  @PathVariable Long guideId) {
        tourService.assignGuideToTour(tourId, guideId);
    }

    @GetMapping("/{tourId}/guides")
    public CustomPage<GuideResponse> getGuidesWithPassportByTour(@PathVariable Long tourId,
                                                                 @RequestBody CustomPageRequest pageRequest) {
        return tourService.getGuidesWithPassportByTour(tourId, pageRequest);
    }

    @PostMapping("/{tourId}/travelers/{travelerId}")
    public void addTravelerToTour(@PathVariable Long tourId,
                                  @PathVariable Long travelerId) {
        tourService.addTravelerToTour(tourId, travelerId);
    }
}
