package az.ingress.service.concret;

import az.ingress.dao.entity.DestinationEntity;
import az.ingress.dao.repository.DestinationRepository;
import az.ingress.exception.NotFoundException;
import az.ingress.model.dto.page.CustomPage;
import az.ingress.model.dto.page.CustomPageRequest;
import az.ingress.model.dto.request.DestinationRequest;
import az.ingress.model.dto.response.DestinationResponse;
import az.ingress.model.mapper.PageMapper;
import az.ingress.service.abstraction.DestinationService;
import az.ingress.service.abstraction.TourService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import static az.ingress.model.enums.ErrorConstants.DESTINATION_NOT_FOUND;
import static az.ingress.model.mapper.DestinationMapper.DESTINATION_MAPPER;

@Slf4j
@Service
@RequiredArgsConstructor
public class DestinationServiceImpl implements DestinationService {

    private final TourService tourService;
    private final DestinationRepository destinationRepository;

    @Override
    public void createDestination(DestinationRequest request) {
        log.info("ActionLog.createDestination.STARTED");
        var destination = DESTINATION_MAPPER.toEntity(request);
        var tour = tourService.fetchTourIfExists(request.getTourId());
        destination.setTour(tour);
        destinationRepository.save(destination);
        log.info("ActionLog.createDestination.SUCCESS");
    }

    @Override
    public CustomPage<DestinationResponse> getDestinationsByTour(Long tourId, CustomPageRequest pageRequest) {
        log.info("ActionLog.getDestinationsByTour.STARTED");
        var pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize());
        var destinations = destinationRepository.findByTourId(tourId, pageable);
        var response = PageMapper.PAGE_MAPPER.toCustomPage(destinations, DESTINATION_MAPPER::toResponse);
        log.info("ActionLog.getDestinationsByTour.SUCCESS");
        return response;
    }

    @Override
    public DestinationResponse getDestination(Long id) {
        log.info("ActionLog.getDestination.STARTED");
        var destination = fetchDestinationIfExists(id);
        var response = DESTINATION_MAPPER.toResponse(destination);
        log.info("ActionLog.getDestination.SUCCESS");
        return response;
    }

    @Override
    public DestinationEntity fetchDestinationIfExists(Long id) {
        return destinationRepository.findById(id).orElseThrow(() -> new NotFoundException(
                DESTINATION_NOT_FOUND.getMessage().formatted(id),
                DESTINATION_NOT_FOUND.getCode()));
    }
}
