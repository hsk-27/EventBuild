package com.eventbuild.dto.ticket;
import com.eventbuild.entity.TicketType;
import com.eventbuild.entity.TicketStatus;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Getter
@Setter
public class TicketResponse {
    private Long id;
    private String ticketNumber;
    private Long registrationId;
    private String eventTitle;
    private String userName;
    private TicketType ticketType;
    private BigDecimal price;
    private TicketStatus status;
    private LocalDateTime issuedAt;
}
