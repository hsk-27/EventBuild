package com.eventbuild.dto.registration;
import com.eventbuild.entity.RegistrationStatus;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
public class RegistrationResponse {
    private Long id;
    private Long userId;
    private String userName;
    private Long eventId;
    private String eventTitle;
    private LocalDateTime registrationDate;
    private RegistrationStatus status;
}
