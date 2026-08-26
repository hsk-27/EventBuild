package com.eventbuild.service;

import com.eventbuild.dto.ticket.CreateTicketRequest;
import com.eventbuild.dto.ticket.TicketResponse;
import com.eventbuild.entity.Registration;
import com.eventbuild.entity.RegistrationStatus;
import com.eventbuild.entity.Ticket;
import com.eventbuild.entity.TicketStatus;
import com.eventbuild.exception.BadRequestException;
import com.eventbuild.exception.ConflictException;
import com.eventbuild.exception.ResourceNotFoundException;
import com.eventbuild.mapper.TicketMapper;
import com.eventbuild.repository.RegistrationRepository;
import com.eventbuild.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TicketService {
    private final TicketRepository ticketRepository;
    private final RegistrationRepository registrationRepository;
    private final TicketMapper ticketMapper;

    @Transactional
    public TicketResponse issueTicket(Long registrationId, CreateTicketRequest request) {
        Registration registration = registrationRepository.findById(registrationId)
                .orElseThrow(() -> new ResourceNotFoundException("Registration not found"));
        
        if (registration.getStatus() == RegistrationStatus.CANCELLED) {
            throw new BadRequestException("Cannot issue ticket for cancelled registration");
        }
        if (ticketRepository.existsByRegistrationId(registrationId)) {
            throw new ConflictException("Ticket already issued for this registration");
        }

        Ticket ticket = new Ticket();
        ticket.setTicketNumber(UUID.randomUUID().toString());
        ticket.setRegistration(registration);
        ticket.setTicketType(request.getTicketType());
        ticket.setPrice(request.getPrice());
        ticket.setStatus(TicketStatus.ACTIVE);
        
        Ticket saved = ticketRepository.save(ticket);
        return ticketMapper.toResponse(saved);
    }

    public TicketResponse getTicketById(Long id) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found"));
        return ticketMapper.toResponse(ticket);
    }

    @Transactional
    public TicketResponse cancelTicket(Long id) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found"));
        ticket.setStatus(TicketStatus.CANCELLED);
        return ticketMapper.toResponse(ticketRepository.save(ticket));
    }

    @Transactional
    public TicketResponse useTicket(Long id) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found"));
        if (ticket.getStatus() == TicketStatus.CANCELLED) {
            throw new BadRequestException("Cannot use a cancelled ticket");
        }
        if (ticket.getStatus() == TicketStatus.USED) {
            throw new BadRequestException("Ticket already used");
        }
        ticket.setStatus(TicketStatus.USED);
        return ticketMapper.toResponse(ticketRepository.save(ticket));
    }
}
