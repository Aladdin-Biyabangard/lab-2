package az.ingress.controller;

import az.ingress.model.dto.page.CustomPage;
import az.ingress.model.dto.page.CustomPageRequest;
import az.ingress.model.dto.request.DestinationRequest;
import az.ingress.model.dto.response.DestinationResponse;
import az.ingress.service.abstraction.DestinationService;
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
@RequestMapping("/api/v1/destinations")
@RequiredArgsConstructor
public class DestinationController {

    private final DestinationService destinationService;

    @PostMapping
    @ResponseStatus(CREATED)
    public void createDestination(@RequestBody DestinationRequest request) {
        destinationService.createDestination(request);
    }

    @GetMapping("/{id}")
    public DestinationResponse getDestination(@PathVariable Long id) {
        return destinationService.getDestination(id);
    }

    @GetMapping("/by-tour/{tourId}")
    public CustomPage<DestinationResponse> getDestinationsByTour(
            @PathVariable Long tourId,
            @RequestBody CustomPageRequest pageRequest) {
        return destinationService.getDestinationsByTour(tourId, pageRequest);
    }
}
