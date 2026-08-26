package com.eventbuild.dto.venue;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
public class VenueResponse {
    private Long id;
    private String name;
    private String address;
    private String city;
    private Integer capacity;
    private LocalDateTime createdAt;
}
