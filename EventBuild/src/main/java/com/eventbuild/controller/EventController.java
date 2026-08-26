package com.eventbuild.controller;

import com.eventbuild.dto.PageResponse;
import com.eventbuild.dto.event.CreateEventRequest;
import com.eventbuild.dto.event.EventResponse;
import com.eventbuild.dto.event.UpdateEventRequest;
import com.eventbuild.entity.EventStatus;
import com.eventbuild.service.EventService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/events")
@RequiredArgsConstructor
public class EventController {
    private final EventService eventService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EventResponse createEvent(@Valid @RequestBody CreateEventRequest request) {
        return eventService.createEvent(request);
    }

    @GetMapping
    public PageResponse<EventResponse> getEvents(
            @RequestParam(required = false) EventStatus status,
            @RequestParam(required = false) String title,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return eventService.getEvents(status, title, page, size);
    }

    @GetMapping("/{id}")
    public EventResponse getEvent(@PathVariable Long id) {
        return eventService.getEventById(id);
    }

    @PutMapping("/{id}")
    public EventResponse updateEvent(@PathVariable Long id, @Valid @RequestBody UpdateEventRequest request) {
        return eventService.updateEvent(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteEvent(@PathVariable Long id) {
        eventService.deleteEvent(id);
    }

    @PatchMapping("/{id}/status")
    public EventResponse changeStatus(@PathVariable Long id, @RequestParam EventStatus status) {
        return eventService.changeEventStatus(id, status);
    }
}
