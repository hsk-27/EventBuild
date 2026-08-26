package com.eventbuild.service;

import com.eventbuild.dto.PageResponse;
import com.eventbuild.dto.venue.CreateVenueRequest;
import com.eventbuild.dto.venue.UpdateVenueRequest;
import com.eventbuild.dto.venue.VenueResponse;
import com.eventbuild.entity.Venue;
import com.eventbuild.exception.ConflictException;
import com.eventbuild.exception.ResourceNotFoundException;
import com.eventbuild.mapper.VenueMapper;
import com.eventbuild.repository.EventRepository;
import com.eventbuild.repository.VenueRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VenueService {
    private final VenueRepository venueRepository;
    private final EventRepository eventRepository;
    private final VenueMapper venueMapper;

    public VenueResponse createVenue(CreateVenueRequest request) {
        Venue venue = venueMapper.toEntity(request);
        Venue saved = venueRepository.save(venue);
        return venueMapper.toResponse(saved);
    }

    public PageResponse<VenueResponse> getAllVenues(int page, int size) {
        Page<Venue> venuePage = venueRepository.findAll(PageRequest.of(page, size));
        List<VenueResponse> responses = venuePage.getContent().stream()
                .map(venueMapper::toResponse)
                .collect(Collectors.toList());
        return new PageResponse<>(responses, venuePage.getNumber(), venuePage.getSize(), 
                                  venuePage.getTotalElements(), venuePage.getTotalPages());
    }

    public VenueResponse getVenueById(Long id) {
        Venue venue = venueRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Venue not found"));
        return venueMapper.toResponse(venue);
    }

    public VenueResponse updateVenue(Long id, UpdateVenueRequest request) {
        Venue venue = venueRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Venue not found"));
        venue.setName(request.getName());
        venue.setAddress(request.getAddress());
        venue.setCity(request.getCity());
        venue.setCapacity(request.getCapacity());
        return venueMapper.toResponse(venueRepository.save(venue));
    }

    public void deleteVenue(Long id) {
        Venue venue = venueRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Venue not found"));
        if (eventRepository.existsByVenueId(id)) {
            throw new ConflictException("Cannot delete venue with existing events");
        }
        venueRepository.delete(venue);
    }
}
