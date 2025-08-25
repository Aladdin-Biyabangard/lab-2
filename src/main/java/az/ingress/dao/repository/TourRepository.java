package az.ingress.dao.repository;

import az.ingress.dao.entity.GuideEntity;
import az.ingress.dao.entity.TourEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Date;
import java.util.List;

public interface TourRepository extends JpaRepository<TourEntity, Long> {
    @Query("SELECT t FROM tours t JOIN t.guides g " +
            "WHERE g.id = :guideId " +
            "AND (t.startDate <= :endDate AND t.endDate >= :startDate)")
    List<TourEntity> findConflictingTours(Long guideId, Date startDate, Date endDate);

    @Query("SELECT g FROM tours tr JOIN tr.guides g JOIN g.passport p WHERE tr.id = :tourId")
    Page<GuideEntity> findGuidesWithPassportByTourId(Long tourId, Pageable pageable);
}
