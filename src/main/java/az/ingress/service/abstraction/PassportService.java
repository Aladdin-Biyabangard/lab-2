package az.ingress.service.abstraction;

import az.ingress.dao.entity.PassportEntity;
import az.ingress.model.dto.request.PassportRequest;
import az.ingress.model.dto.response.PassportResponse;

public interface PassportService {

    void createPassport(PassportRequest request);

    PassportResponse getPassport(Long id);

    PassportEntity fetchPassportIfExists(Long id);
}
