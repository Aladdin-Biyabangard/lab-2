package az.ingress.controller;

import az.ingress.model.dto.page.CustomPage;
import az.ingress.model.dto.page.CustomPageRequest;
import az.ingress.model.dto.request.GuideRequest;
import az.ingress.model.dto.response.GuideResponse;
import az.ingress.service.abstraction.GuideService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;

import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequestMapping("/api/v1/guides")
@RequiredArgsConstructor
public class GuideController {

    private final GuideService guideService;

    @PostMapping
    @ResponseStatus(CREATED)
    public void createGuide(@RequestBody GuideRequest request) {
        guideService.createGuide(request);
    }

    @GetMapping("/{id}")
    public GuideResponse getGuideById(@PathVariable Long id) {
        return guideService.getGuideById(id);
    }

    @GetMapping("/available")
    public CustomPage<GuideResponse> getAvailableGuides(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date startDate,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date endDate,
            @RequestBody CustomPageRequest pageRequest) {
        return guideService.getAvailableGuides(startDate, endDate, pageRequest);
    }
}
