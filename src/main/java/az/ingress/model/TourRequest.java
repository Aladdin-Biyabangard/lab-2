package az.ingress.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static lombok.AccessLevel.PRIVATE;

@Data
@FieldDefaults(level = PRIVATE)
@AllArgsConstructor
public class TourRequest {
    String name;

    String description;

    BigDecimal price;

    LocalDateTime startDate;

    LocalDateTime endDate;
}
