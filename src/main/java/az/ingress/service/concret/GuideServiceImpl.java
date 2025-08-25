package az.ingress.service.concret;

import az.ingress.dao.entity.GuideEntity;
import az.ingress.dao.repository.GuideRepository;
import az.ingress.exception.NotFoundException;
import az.ingress.model.dto.page.CustomPage;
import az.ingress.model.dto.page.CustomPageRequest;
import az.ingress.model.dto.request.GuideRequest;
import az.ingress.model.dto.response.GuideResponse;
import az.ingress.service.abstraction.GuideService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.Date;

import static az.ingress.model.enums.ErrorConstants.GUIDE_NOT_FOUND;
import static az.ingress.model.mapper.GuideMapper.GUIDE_MAPPER;
import static az.ingress.model.mapper.PageMapper.PAGE_MAPPER;

@Slf4j
@Service
@RequiredArgsConstructor
public class GuideServiceImpl implements GuideService {


    private final GuideRepository guideRepository;

    @Override
    public void createGuide(GuideRequest request) {
        log.info("ActionLog.createGuide.STARTED");
        var guide = GUIDE_MAPPER.toEntity(request);
        guideRepository.save(guide);
        log.info("ActionLog.createGuide.SUCCESS");
    }

    @Override
    public GuideResponse getGuideById(Long id) {
        log.info("ActionLog.getGuideById.STARTED");
        var guide = fetchGuideById(id);
        var response = GUIDE_MAPPER.toResponse(guide);
        log.info("ActionLog.getGuideById.SUCCESS");
        return response;
    }

    @Override
    public CustomPage<GuideResponse> getAvailableGuides(Date startDate, Date endDate, CustomPageRequest pageRequest) {
        log.info("ActionLog.getAvailableGuides.STARTED start: {}, end: {}", startDate, endDate);
        var pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize());
        var guides = guideRepository.findAvailableGuides(startDate, endDate, pageable);
        var response = PAGE_MAPPER.toCustomPage(guides, GUIDE_MAPPER::toResponse);
        log.info("ActionLog.getAvailableGuides.SUCCESS start: {}, end: {}", startDate, endDate);
        return response;
    }

    @Override
    public GuideEntity fetchGuideById(Long id) {
        return guideRepository.findById(id).orElseThrow(() -> new NotFoundException(
                GUIDE_NOT_FOUND.getMessage().formatted(id),
                GUIDE_NOT_FOUND.getCode()));
    }
}
