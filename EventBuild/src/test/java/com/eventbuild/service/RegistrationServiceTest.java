package com.eventbuild.service;

import com.eventbuild.dto.registration.CreateRegistrationRequest;
import com.eventbuild.entity.*;
import com.eventbuild.exception.BadRequestException;
import com.eventbuild.exception.ConflictException;
import com.eventbuild.mapper.RegistrationMapper;
import com.eventbuild.repository.EventRepository;
import com.eventbuild.repository.RegistrationRepository;
import com.eventbuild.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RegistrationServiceTest {

    @Mock
    private RegistrationRepository registrationRepository;
    @Mock
    private EventRepository eventRepository;
    @Mock
    private UserRepository userRepository;
    @Mock
    private RegistrationMapper registrationMapper;

    @InjectMocks
    private RegistrationService registrationService;

    private User testUser;
    private Event testEvent;

    @BeforeEach
    void setUp() {
        testUser = new User();
        testUser.setId(1L);
        testUser.setName("Test User");

        testEvent = new Event();
        testEvent.setId(1L);
        testEvent.setTitle("Test Event");
        testEvent.setCapacity(10);
        testEvent.setStatus(EventStatus.PUBLISHED);
    }

    @Test
    void registerForEvent_Success() {
        CreateRegistrationRequest req = new CreateRegistrationRequest();
        req.setUserId(1L);

        when(eventRepository.findById(1L)).thenReturn(Optional.of(testEvent));
        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
        when(registrationRepository.existsByUserIdAndEventId(1L, 1L)).thenReturn(false);
        when(registrationRepository.countByEventIdAndStatus(1L, RegistrationStatus.CONFIRMED)).thenReturn(5);

        Registration savedReg = new Registration();
        when(registrationRepository.save(any(Registration.class))).thenReturn(savedReg);

        registrationService.registerForEvent(1L, req);

        verify(registrationRepository, times(1)).save(any(Registration.class));
    }

    @Test
    void registerForEvent_EventCancelled() {
        testEvent.setStatus(EventStatus.CANCELLED);
        CreateRegistrationRequest req = new CreateRegistrationRequest();
        req.setUserId(1L);

        when(eventRepository.findById(1L)).thenReturn(Optional.of(testEvent));
        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));

        assertThrows(BadRequestException.class, () -> registrationService.registerForEvent(1L, req));
    }

    @Test
    void registerForEvent_DuplicateRegistration() {
        CreateRegistrationRequest req = new CreateRegistrationRequest();
        req.setUserId(1L);

        when(eventRepository.findById(1L)).thenReturn(Optional.of(testEvent));
        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
        when(registrationRepository.existsByUserIdAndEventId(1L, 1L)).thenReturn(true);

        assertThrows(ConflictException.class, () -> registrationService.registerForEvent(1L, req));
    }

    @Test
    void registerForEvent_CapacityFull() {
        CreateRegistrationRequest req = new CreateRegistrationRequest();
        req.setUserId(1L);

        when(eventRepository.findById(1L)).thenReturn(Optional.of(testEvent));
        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
        when(registrationRepository.existsByUserIdAndEventId(1L, 1L)).thenReturn(false);
        when(registrationRepository.countByEventIdAndStatus(1L, RegistrationStatus.CONFIRMED)).thenReturn(10); // Capacity is 10

        assertThrows(BadRequestException.class, () -> registrationService.registerForEvent(1L, req));
    }
}
