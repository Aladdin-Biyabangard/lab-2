package az.ingress.model.enums;

import lombok.Getter;

@Getter
public enum ErrorConstants {

    TOUR_NOT_FOUND("TOUR_NOT_FOUND", "Tour not found with id: %s"),
    GUIDE_NOT_FOUND("GUIDE_NOT_FOUND", "Guide not found with id: %s"),
    TRAVELER_NOT_FOUND("TRAVELER_NOT_FOUND", "Traveler not found with id: %s"),
    DESTINATION_NOT_FOUND("DESTINATION_NOT_FOUND", "Destination not found with id: %s"),
    PASSPORT_NOT_FOUND("PASSPORT_NOT_FOUND", "Passport not found with id: %s");

    private final String code;
    private final String message;

    ErrorConstants(String code, String message) {
        this.code = code;
        this.message = message;
    }
}
