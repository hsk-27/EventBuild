package com.eventbuild.service;

import com.eventbuild.dto.PageResponse;
import com.eventbuild.dto.event.CreateEventRequest;
import com.eventbuild.dto.event.UpdateEventRequest;
import com.eventbuild.dto.event.EventResponse;
import com.eventbuild.entity.Event;
import com.eventbuild.entity.EventStatus;
import com.eventbuild.entity.User;
import com.eventbuild.entity.Venue;
import com.eventbuild.exception.BadRequestException;
import com.eventbuild.exception.ResourceNotFoundException;
import com.eventbuild.mapper.EventMapper;
import com.eventbuild.repository.EventRepository;
import com.eventbuild.repository.UserRepository;
import com.eventbuild.repository.VenueRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EventService {
    private final EventRepository eventRepository;
    private final UserRepository userRepository;
    private final VenueRepository venueRepository;
    private final EventMapper eventMapper;

    @Transactional
    public EventResponse createEvent(CreateEventRequest request) {
        User organizer = userRepository.findById(request.getOrganizerId())
                .orElseThrow(() -> new ResourceNotFoundException("Organizer not found"));
        Venue venue = venueRepository.findById(request.getVenueId())
                .orElseThrow(() -> new ResourceNotFoundException("Venue not found"));
        
        Event event = eventMapper.toEntity(request, organizer, venue);
        event.setStatus(EventStatus.DRAFT);
        Event saved = eventRepository.save(event);
        return eventMapper.toResponse(saved);
    }

    public PageResponse<EventResponse> getEvents(EventStatus status, String title, int page, int size) {
        Page<Event> eventPage = eventRepository.findByStatusAndTitleContainingIgnoreCase(
                status, title, PageRequest.of(page, size));
        List<EventResponse> responses = eventPage.getContent().stream()
                .map(eventMapper::toResponse)
                .collect(Collectors.toList());
        return new PageResponse<>(responses, eventPage.getNumber(), eventPage.getSize(),
                                  eventPage.getTotalElements(), eventPage.getTotalPages());
    }

    public EventResponse getEventById(Long id) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));
        return eventMapper.toResponse(event);
    }

    @Transactional
    public EventResponse updateEvent(Long id, UpdateEventRequest request) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));
        
        event.setTitle(request.getTitle());
        event.setDescription(request.getDescription());
        event.setEventDate(request.getEventDate());
        event.setStartTime(request.getStartTime());
        event.setEndTime(request.getEndTime());
        event.setCapacity(request.getCapacity());
        
        return eventMapper.toResponse(eventRepository.save(event));
    }

    @Transactional
    public void deleteEvent(Long id) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));
        if (event.getStatus() != EventStatus.DRAFT && event.getStatus() != EventStatus.CANCELLED) {
            throw new BadRequestException("Only DRAFT or CANCELLED events can be deleted");
        }
        eventRepository.delete(event);
    }

    @Transactional
    public EventResponse changeEventStatus(Long id, EventStatus status) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));
        event.setStatus(status);
        return eventMapper.toResponse(eventRepository.save(event));
    }
}
