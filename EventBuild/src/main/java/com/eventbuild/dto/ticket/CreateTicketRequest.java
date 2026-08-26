package com.eventbuild.dto.ticket;
import com.eventbuild.entity.TicketType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;

@Getter
@Setter
public class CreateTicketRequest {
    @NotNull
    private TicketType ticketType;
    @NotNull
    @PositiveOrZero
    private BigDecimal price;
}
