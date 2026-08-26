package com.eventbuild.controller;

import com.eventbuild.dto.ticket.CreateTicketRequest;
import com.eventbuild.dto.ticket.TicketResponse;
import com.eventbuild.service.TicketService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class TicketController {
    private final TicketService ticketService;

    @PostMapping("/registrations/{registrationId}/ticket")
    @ResponseStatus(HttpStatus.CREATED)
    public TicketResponse issueTicket(@PathVariable Long registrationId, @Valid @RequestBody CreateTicketRequest request) {
        return ticketService.issueTicket(registrationId, request);
    }

    @GetMapping("/tickets/{id}")
    public TicketResponse getTicket(@PathVariable Long id) {
        return ticketService.getTicketById(id);
    }

    @PatchMapping("/tickets/{id}/cancel")
    public TicketResponse cancelTicket(@PathVariable Long id) {
        return ticketService.cancelTicket(id);
    }

    @PatchMapping("/tickets/{id}/use")
    public TicketResponse useTicket(@PathVariable Long id) {
        return ticketService.useTicket(id);
    }
}
