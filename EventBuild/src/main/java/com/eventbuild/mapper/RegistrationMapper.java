package com.eventbuild.mapper;

import com.eventbuild.dto.registration.RegistrationResponse;
import com.eventbuild.entity.Registration;
import org.springframework.stereotype.Component;

@Component
public class RegistrationMapper {
    public RegistrationResponse toResponse(Registration registration) {
        RegistrationResponse response = new RegistrationResponse();
        response.setId(registration.getId());
        response.setUserId(registration.getUser().getId());
        response.setUserName(registration.getUser().getName());
        response.setEventId(registration.getEvent().getId());
        response.setEventTitle(registration.getEvent().getTitle());
        response.setRegistrationDate(registration.getRegistrationDate());
        response.setStatus(registration.getStatus());
        return response;
    }
}
