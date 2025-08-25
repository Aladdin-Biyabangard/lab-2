package az.ingress.service.concret;

import az.ingress.dao.entity.TourEntity;
import az.ingress.dao.repository.TourRepository;
import az.ingress.exception.NotFoundException;
import az.ingress.model.dto.page.CustomPage;
import az.ingress.model.dto.page.CustomPageRequest;
import az.ingress.model.dto.request.TourRequest;
import az.ingress.model.dto.response.GuideResponse;
import az.ingress.model.dto.response.TourResponse;
import az.ingress.model.mapper.PageMapper;
import az.ingress.service.abstraction.GuideService;
import az.ingress.service.abstraction.TourService;
import az.ingress.service.abstraction.TravelerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import static az.ingress.model.enums.ErrorConstants.TOUR_NOT_FOUND;
import static az.ingress.model.mapper.GuideMapper.GUIDE_MAPPER;
import static az.ingress.model.mapper.TourMapper.TOUR_MAPPER;

@Slf4j
@Service
@RequiredArgsConstructor
public class TourServiceImpl implements TourService {


    private final TourRepository tourRepository;
    private final TravelerService travelerService;
    private final GuideService guideService;

    @Override
    public void createTour(TourRequest request) {
        log.info("ActionLog.createTour.STARTED");
        var tourEntity = TOUR_MAPPER.tourEntity(request);
        tourRepository.save(tourEntity);
        log.info("ActionLog.createTour.SUCCESS");
    }

    @Override
    public void assignGuideToTour(Long tourId, Long guideId) {
        log.info("ActionLog.assignGuideToTour.STARTED");
        var tour = fetchTourIfExists(tourId);
        var guide = guideService.fetchGuideById(guideId);

        var conflicts = tourRepository.findConflictingTours(guideId, tour.getStartDate(), tour.getEndDate());
        if (!conflicts.isEmpty()) {
            throw new IllegalStateException("Guide is already assigned to another tour during this period!");
        }
        tour.getGuides().add(guide);
        tourRepository.save(tour);
        log.info("ActionLog.assignGuideToTour.SUCCESS");
    }

    @Override
    public TourResponse getTour(Long id) {
        log.info("ActionLog.getTour.STARTED");
        var tour = fetchTourIfExists(id);
        var response = TOUR_MAPPER.tourResponse(tour);
        log.info("ActionLog.getTour.SUCCESS");
        return response;
    }

    @Override
    public CustomPage<GuideResponse> getGuidesWithPassportByTour(Long tourId, CustomPageRequest pageRequest) {
        log.info("ActionLog.getGuidesWithPassportByTour.STARTED tourId: {}", tourId);
        var pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize());
        var guides = tourRepository.findGuidesWithPassportByTourId(tourId, pageable);
        var response = PageMapper.PAGE_MAPPER.toCustomPage(guides, GUIDE_MAPPER::toResponse);
        log.info("ActionLog.getGuidesWithPassportByTour.SUCCESS tourId: {}", tourId);
        return response;
    }

    @Override
    public void addTravelerToTour(Long tourId, Long travelerId) {
        log.info("ActionLog.addTravelerToTour.STARTED");
        var tour = fetchTourIfExists(tourId);
        var traveler = travelerService.fetchTravelerIfExists(travelerId);
        tour.getTravelers().add(traveler);
        tourRepository.save(tour);
        log.info("ActionLog.addTravelerToTour.SUCCESS");
    }


    @Override
    public TourEntity fetchTourIfExists(Long id) {
        log.info("ActionLog.fetchTourIfExists.STARTED");
        return tourRepository.findById(id).orElseThrow(() -> new NotFoundException(
                TOUR_NOT_FOUND.getMessage().formatted(id),
                TOUR_NOT_FOUND.getCode()));
    }
}
