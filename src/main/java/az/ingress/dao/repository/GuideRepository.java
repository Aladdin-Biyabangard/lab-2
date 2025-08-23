package az.ingress.dao.repository;

import az.ingress.dao.entity.GuideEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GuideRepository extends JpaRepository<GuideEntity, Long> {
}
