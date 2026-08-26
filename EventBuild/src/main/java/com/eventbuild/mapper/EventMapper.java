package com.eventbuild.mapper;

import com.eventbuild.dto.event.CreateEventRequest;
import com.eventbuild.dto.event.EventResponse;
import com.eventbuild.entity.Event;
import com.eventbuild.entity.User;
import com.eventbuild.entity.Venue;
import org.springframework.stereotype.Component;

@Component
public class EventMapper {
    public Event toEntity(CreateEventRequest request, User organizer, Venue venue) {
        Event event = new Event();
        event.setTitle(request.getTitle());
        event.setDescription(request.getDescription());
        event.setEventDate(request.getEventDate());
        event.setStartTime(request.getStartTime());
        event.setEndTime(request.getEndTime());
        event.setCapacity(request.getCapacity());
        event.setOrganizer(organizer);
        event.setVenue(venue);
        return event;
    }

    public EventResponse toResponse(Event event) {
        EventResponse response = new EventResponse();
        response.setId(event.getId());
        response.setTitle(event.getTitle());
        response.setDescription(event.getDescription());
        response.setEventDate(event.getEventDate());
        response.setStartTime(event.getStartTime());
        response.setEndTime(event.getEndTime());
        response.setStatus(event.getStatus());
        response.setCapacity(event.getCapacity());
        response.setOrganizerId(event.getOrganizer().getId());
        response.setOrganizerName(event.getOrganizer().getName());
        response.setVenueId(event.getVenue().getId());
        response.setVenueName(event.getVenue().getName());
        response.setCreatedAt(event.getCreatedAt());
        response.setUpdatedAt(event.getUpdatedAt());
        return response;
    }
}
