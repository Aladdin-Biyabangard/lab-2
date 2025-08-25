package az.ingress.service.concret;

import az.ingress.dao.entity.PassportEntity;
import az.ingress.dao.repository.PassportRepository;
import az.ingress.exception.NotFoundException;
import az.ingress.model.dto.request.PassportRequest;
import az.ingress.model.dto.response.PassportResponse;
import az.ingress.service.abstraction.GuideService;
import az.ingress.service.abstraction.PassportService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import static az.ingress.model.enums.ErrorConstants.PASSPORT_NOT_FOUND;
import static az.ingress.model.mapper.PassportMapper.PASSPORT_MAPPER;

@Slf4j
@Service
@RequiredArgsConstructor
public class PassportServiceImpl implements PassportService {

    private final GuideService guideService;
    private final PassportRepository passportRepository;

    @Override
    public void createPassport(PassportRequest request) {
        log.info("ActionLog.createPassport.STARTED");
        var passport = PASSPORT_MAPPER.toEntity(request);
        var guide = guideService.fetchGuideById(request.getGuideId());
        passport.setGuide(guide);
        passportRepository.save(passport);
        log.info("ActionLog.createPassport.SUCCESS");
    }

    @Override
    public PassportResponse getPassport(Long id) {
        log.info("ActionLog.getPassport.STARTED id: {}", id);
        var passport = fetchPassportIfExists(id);
        var response = PASSPORT_MAPPER.toResponse(passport);
        log.info("ActionLog.getPassport.SUCCESS id: {}", id);
        return response;
    }

    @Override
    public PassportEntity fetchPassportIfExists(Long id) {
        return passportRepository.findById(id).orElseThrow(() -> new NotFoundException(
                PASSPORT_NOT_FOUND.getMessage().formatted(id),
                PASSPORT_NOT_FOUND.getCode()));
    }
}
