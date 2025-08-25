package az.ingress.controller;

import az.ingress.model.dto.page.CustomPage;
import az.ingress.model.dto.page.CustomPageRequest;
import az.ingress.model.dto.request.TravelerRequest;
import az.ingress.model.dto.response.TourResponse;
import az.ingress.model.dto.response.TravelerResponse;
import az.ingress.service.abstraction.TravelerService;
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
@RequestMapping("/api/v1/travelers")
@RequiredArgsConstructor
public class TravelerController {

    private final TravelerService travelerService;

    @PostMapping
    @ResponseStatus(CREATED)
    public void createTraveler(@RequestBody TravelerRequest request) {
        travelerService.createTraveler(request);
    }

    @GetMapping("/{id}")
    public TravelerResponse getTraveler(@PathVariable Long id) {
        return travelerService.getTraveler(id);
    }

    @GetMapping("/tour/{tourId}")
    public CustomPage<TravelerResponse> getTravelersByTour(@PathVariable Long tourId,
                                                           @RequestBody CustomPageRequest pageRequest) {
        return travelerService.getTravelersByTour(tourId, pageRequest);
    }

    @GetMapping("/{travelerId}/tours")
    public CustomPage<TourResponse> getToursByTraveler(@PathVariable Long travelerId,
                                                       @RequestBody CustomPageRequest pageRequest) {
        return travelerService.getToursByTraveler(travelerId, pageRequest);
    }
}
