package com.eventbuild.repository;

import com.eventbuild.entity.Registration;
import com.eventbuild.entity.RegistrationStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RegistrationRepository extends JpaRepository<Registration, Long> {
    boolean existsByUserIdAndEventId(Long userId, Long eventId);
    int countByEventIdAndStatus(Long eventId, RegistrationStatus status);
    Page<Registration> findByEventId(Long eventId, Pageable pageable);
    List<Registration> findByUserId(Long userId);
}
