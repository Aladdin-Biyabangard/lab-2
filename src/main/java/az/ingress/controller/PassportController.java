package az.ingress.controller;

import az.ingress.model.dto.request.PassportRequest;
import az.ingress.model.dto.response.PassportResponse;
import az.ingress.service.abstraction.PassportService;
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
@RequestMapping("/api/v1/passports")
@RequiredArgsConstructor
public class PassportController {

    private final PassportService passportService;

    @PostMapping
    @ResponseStatus(CREATED)
    public void createPassport(@RequestBody PassportRequest request) {
        passportService.createPassport(request);
    }

    @GetMapping("/{id}")
    public PassportResponse getPassport(@PathVariable Long id) {
        return passportService.getPassport(id);
    }
}
