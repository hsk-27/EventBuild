package com.eventbuild.controller;

import com.eventbuild.dto.PageResponse;
import com.eventbuild.dto.registration.CreateRegistrationRequest;
import com.eventbuild.dto.registration.RegistrationResponse;
import com.eventbuild.service.RegistrationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class RegistrationController {
    private final RegistrationService registrationService;

    @PostMapping("/events/{eventId}/registrations")
    @ResponseStatus(HttpStatus.CREATED)
    public RegistrationResponse register(@PathVariable Long eventId, @Valid @RequestBody CreateRegistrationRequest request) {
        return registrationService.registerForEvent(eventId, request);
    }

    @GetMapping("/events/{eventId}/registrations")
    public PageResponse<RegistrationResponse> getRegistrationsForEvent(
            @PathVariable Long eventId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return registrationService.getRegistrationsForEvent(eventId, page, size);
    }

    @GetMapping("/registrations/{id}")
    public RegistrationResponse getRegistration(@PathVariable Long id) {
        return registrationService.getRegistrationById(id);
    }

    @PatchMapping("/registrations/{id}/cancel")
    public RegistrationResponse cancelRegistration(@PathVariable Long id) {
        return registrationService.cancelRegistration(id);
    }
}
