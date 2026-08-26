package com.eventbuild.repository;

import com.eventbuild.entity.Event;
import com.eventbuild.entity.EventStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface EventRepository extends JpaRepository<Event, Long> {
    Page<Event> findByStatus(EventStatus status, Pageable pageable);
    
    @Query("SELECT e FROM Event e WHERE (:status IS NULL OR e.status = :status) " +
           "AND (CAST(:title AS text) IS NULL OR LOWER(e.title) LIKE LOWER(CONCAT('%', CAST(:title AS text), '%')))")
    Page<Event> findByStatusAndTitleContainingIgnoreCase(@Param("status") EventStatus status, 
                                                         @Param("title") String title, 
                                                         Pageable pageable);
    
    boolean existsByVenueId(Long venueId);
}
