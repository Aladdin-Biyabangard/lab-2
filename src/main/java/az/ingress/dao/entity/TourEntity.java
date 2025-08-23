package az.ingress.dao.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.OneToMany;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static javax.persistence.CascadeType.MERGE;
import static javax.persistence.CascadeType.PERSIST;
import static javax.persistence.FetchType.LAZY;
import static javax.persistence.GenerationType.IDENTITY;
import static lombok.AccessLevel.PRIVATE;

@Getter
@Setter
@Builder
@Entity(name = "tours")
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
@FieldDefaults(level = PRIVATE)
public class TourEntity {

    @Id
    @GeneratedValue(strategy = IDENTITY)
    Long id;

    String name;

    String description;

    BigDecimal price;

    LocalDateTime startDate;

    LocalDateTime endDate;

    @OneToMany(mappedBy = "tour", cascade = {MERGE, PERSIST}, fetch = LAZY)
    private List<DestinationEntity> destinations = new ArrayList<>();


    @ManyToMany
    @JoinTable(
            name = "tour_travelers",
            joinColumns = @JoinColumn(name = "tour_id"),
            inverseJoinColumns = @JoinColumn(name = "traveler_id")
    )
    private List<TravelerEntity> travelers = new ArrayList<>();
}

