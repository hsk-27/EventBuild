package com.eventbuild.mapper;

import com.eventbuild.dto.venue.CreateVenueRequest;
import com.eventbuild.dto.venue.VenueResponse;
import com.eventbuild.entity.Venue;
import org.springframework.stereotype.Component;

@Component
public class VenueMapper {
    public Venue toEntity(CreateVenueRequest request) {
        Venue venue = new Venue();
        venue.setName(request.getName());
        venue.setAddress(request.getAddress());
        venue.setCity(request.getCity());
        venue.setCapacity(request.getCapacity());
        return venue;
    }

    public VenueResponse toResponse(Venue venue) {
        VenueResponse response = new VenueResponse();
        response.setId(venue.getId());
        response.setName(venue.getName());
        response.setAddress(venue.getAddress());
        response.setCity(venue.getCity());
        response.setCapacity(venue.getCapacity());
        response.setCreatedAt(venue.getCreatedAt());
        return response;
    }
}
