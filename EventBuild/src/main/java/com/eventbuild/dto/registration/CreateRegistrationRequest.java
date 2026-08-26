package com.eventbuild.dto.registration;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateRegistrationRequest {
    @NotNull
    private Long userId;
}
