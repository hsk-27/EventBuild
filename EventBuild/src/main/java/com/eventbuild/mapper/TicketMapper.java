package com.eventbuild.mapper;

import com.eventbuild.dto.ticket.TicketResponse;
import com.eventbuild.entity.Ticket;
import org.springframework.stereotype.Component;

@Component
public class TicketMapper {
    public TicketResponse toResponse(Ticket ticket) {
        TicketResponse response = new TicketResponse();
        response.setId(ticket.getId());
        response.setTicketNumber(ticket.getTicketNumber());
        response.setRegistrationId(ticket.getRegistration().getId());
        response.setEventTitle(ticket.getRegistration().getEvent().getTitle());
        response.setUserName(ticket.getRegistration().getUser().getName());
        response.setTicketType(ticket.getTicketType());
        response.setPrice(ticket.getPrice());
        response.setStatus(ticket.getStatus());
        response.setIssuedAt(ticket.getIssuedAt());
        return response;
    }
}
