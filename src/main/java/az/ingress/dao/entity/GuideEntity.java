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
import javax.persistence.ManyToMany;
import javax.persistence.OneToOne;
import java.util.HashSet;
import java.util.Set;

import static javax.persistence.CascadeType.MERGE;
import static javax.persistence.CascadeType.PERSIST;
import static javax.persistence.GenerationType.IDENTITY;
import static lombok.AccessLevel.PRIVATE;

@Getter
@Setter
@Builder
@Entity(name = "guids")
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
@FieldDefaults(level = PRIVATE)
public class GuideEntity {

    @Id
    @GeneratedValue(strategy = IDENTITY)
    Long id;

    String name;

    String email;

    String phoneNumber;

    @ManyToMany(mappedBy = "guides")
    private Set<TourEntity> tourEntities = new HashSet<>();

    @OneToOne(mappedBy = "guide", cascade = {MERGE, PERSIST}, orphanRemoval = true)
    private PassportEntity passport;
}
