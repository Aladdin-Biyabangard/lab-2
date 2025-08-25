package az.ingress.dao.repository;

import az.ingress.dao.entity.GuideEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Date;

public interface GuideRepository extends JpaRepository<GuideEntity, Long> {
    @Query("SELECT g FROM guids g " +
            "WHERE g.id NOT IN (" +
            "   SELECT g2.id FROM tours t JOIN t.guides g2 " +
            "   WHERE (t.startDate <= :endDate AND t.endDate >= :startDate)" +
            ")")
    Page<GuideEntity> findAvailableGuides(Date startDate, Date endDate, Pageable pageable);
}
