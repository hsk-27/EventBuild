package com.eventbuild.dto.event;

import com.eventbuild.entity.EventStatus;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Getter
@Setter
public class EventResponse {
    private Long id;
    private String title;
    private String description;
    private LocalDate eventDate;
    private LocalTime startTime;
    private LocalTime endTime;
    private EventStatus status;
    private Integer capacity;
    private Long organizerId;
    private String organizerName;
    private Long venueId;
    private String venueName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
