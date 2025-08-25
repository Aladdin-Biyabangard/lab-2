package az.ingress.dao.repository;

import az.ingress.dao.entity.TourEntity;
import az.ingress.dao.entity.TravelerEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface TravelerRepository extends JpaRepository<TravelerEntity, Long> {

    @Query("SELECT t FROM tours tr JOIN tr.travelers t WHERE tr.id = :tourId")
    Page<TravelerEntity> findByTourId(Long tourId, Pageable pageable);

    @Query("SELECT tr FROM tours tr JOIN tr.travelers t WHERE t.id = :travelerId")
    Page<TourEntity> findToursByTravelerId(Long travelerId, Pageable pageable);
}
