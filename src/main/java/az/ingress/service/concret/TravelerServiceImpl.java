package az.ingress.service.concret;

import az.ingress.dao.entity.TravelerEntity;
import az.ingress.dao.repository.TravelerRepository;
import az.ingress.exception.NotFoundException;
import az.ingress.model.dto.page.CustomPage;
import az.ingress.model.dto.page.CustomPageRequest;
import az.ingress.model.dto.request.TravelerRequest;
import az.ingress.model.dto.response.TourResponse;
import az.ingress.model.dto.response.TravelerResponse;
import az.ingress.service.abstraction.TravelerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import static az.ingress.model.enums.ErrorConstants.TRAVELER_NOT_FOUND;
import static az.ingress.model.mapper.PageMapper.PAGE_MAPPER;
import static az.ingress.model.mapper.TourMapper.TOUR_MAPPER;
import static az.ingress.model.mapper.TravelerMapper.TRAVELER_MAPPER;

@Slf4j
@Service
@RequiredArgsConstructor
public class TravelerServiceImpl implements TravelerService {

    private final TravelerRepository travelerRepository;

    @Override
    public void createTraveler(TravelerRequest request) {
        log.info("ActionLog.createTraveler.STARTED");
        var traveler = TRAVELER_MAPPER.toEntity(request);
        travelerRepository.save(traveler);
        log.info("ActionLog.createTraveler.SUCCESS");
    }

    @Override
    public TravelerResponse getTraveler(Long id) {
        log.info("ActionLog.getTraveler.STARTED");
        var traveler = fetchTravelerIfExists(id);
        var response = TRAVELER_MAPPER.toResponse(traveler);
        log.info("ActionLog.getTraveler.SUCCESS");
        return response;
    }

    @Override
    public CustomPage<TravelerResponse> getTravelersByTour(Long tourId, CustomPageRequest pageRequest) {
        log.info("ActionLog.getTravelersByTour.STARTED");
        var pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize());
        var travelers = travelerRepository.findByTourId(tourId, pageable);
        var response = PAGE_MAPPER.toCustomPage(travelers, TRAVELER_MAPPER::toResponse);
        log.info("ActionLog.getTravelersByTour.SUCCESS");
        return response;
    }

    @Override
    public CustomPage<TourResponse> getToursByTraveler(Long travelerId, CustomPageRequest pageRequest) {
        log.info("ActionLog.getToursByTraveler.STARTED travelerId: {}", travelerId);
        var pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize());
        var tours = travelerRepository.findToursByTravelerId(travelerId, pageable);
        var response = PAGE_MAPPER.toCustomPage(tours, TOUR_MAPPER::tourResponse);
        log.info("ActionLog.getToursByTraveler.SUCCESS travelerId: {}", travelerId);
        return response;
    }

    @Override
    public TravelerEntity fetchTravelerIfExists(Long id) {
        return travelerRepository.findById(id).orElseThrow(() -> new NotFoundException(
                TRAVELER_NOT_FOUND.getMessage().formatted(id),
                TRAVELER_NOT_FOUND.getCode()));
    }
}
