package com.eventbuild.repository;

import com.eventbuild.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
    boolean existsByTicketNumber(String ticketNumber);
    boolean existsByRegistrationId(Long registrationId);
}
