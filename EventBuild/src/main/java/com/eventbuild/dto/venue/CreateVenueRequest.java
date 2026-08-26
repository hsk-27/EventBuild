package com.eventbuild.dto.venue;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateVenueRequest {
    @NotBlank
    private String name;
    private String address;
    @NotBlank
    private String city;
    @NotNull
    @Positive
    private Integer capacity;
}
