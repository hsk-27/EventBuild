package com.eventbuild.service;

import com.eventbuild.dto.PageResponse;
import com.eventbuild.dto.registration.CreateRegistrationRequest;
import com.eventbuild.dto.registration.RegistrationResponse;
import com.eventbuild.entity.Event;
import com.eventbuild.entity.EventStatus;
import com.eventbuild.entity.Registration;
import com.eventbuild.entity.RegistrationStatus;
import com.eventbuild.entity.User;
import com.eventbuild.exception.BadRequestException;
import com.eventbuild.exception.ConflictException;
import com.eventbuild.exception.ResourceNotFoundException;
import com.eventbuild.mapper.RegistrationMapper;
import com.eventbuild.repository.EventRepository;
import com.eventbuild.repository.RegistrationRepository;
import com.eventbuild.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RegistrationService {
    private final RegistrationRepository registrationRepository;
    private final EventRepository eventRepository;
    private final UserRepository userRepository;
    private final RegistrationMapper registrationMapper;

    @Transactional
    public RegistrationResponse registerForEvent(Long eventId, CreateRegistrationRequest request) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (event.getStatus() == EventStatus.CANCELLED) {
            throw new BadRequestException("Cannot register for cancelled event");
        }
        if (event.getStatus() == EventStatus.COMPLETED) {
            throw new BadRequestException("Cannot register for completed event");
        }
        
        if (registrationRepository.existsByUserIdAndEventId(user.getId(), event.getId())) {
            throw new ConflictException("User is already registered for this event");
        }

        int currentRegistrations = registrationRepository.countByEventIdAndStatus(eventId, RegistrationStatus.CONFIRMED);
        if (currentRegistrations >= event.getCapacity()) {
            throw new BadRequestException("Event capacity reached");
        }

        Registration registration = new Registration();
        registration.setUser(user);
        registration.setEvent(event);
        registration.setStatus(RegistrationStatus.CONFIRMED);
        
        Registration saved = registrationRepository.save(registration);
        return registrationMapper.toResponse(saved);
    }

    public PageResponse<RegistrationResponse> getRegistrationsForEvent(Long eventId, int page, int size) {
        if (!eventRepository.existsById(eventId)) {
            throw new ResourceNotFoundException("Event not found");
        }
        Page<Registration> regPage = registrationRepository.findByEventId(eventId, PageRequest.of(page, size));
        List<RegistrationResponse> responses = regPage.getContent().stream()
                .map(registrationMapper::toResponse)
                .collect(Collectors.toList());
        return new PageResponse<>(responses, regPage.getNumber(), regPage.getSize(),
                                  regPage.getTotalElements(), regPage.getTotalPages());
    }

    public RegistrationResponse getRegistrationById(Long id) {
        Registration reg = registrationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Registration not found"));
        return registrationMapper.toResponse(reg);
    }

    @Transactional
    public RegistrationResponse cancelRegistration(Long id) {
        Registration reg = registrationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Registration not found"));
        reg.setStatus(RegistrationStatus.CANCELLED);
        return registrationMapper.toResponse(registrationRepository.save(reg));
    }
}
