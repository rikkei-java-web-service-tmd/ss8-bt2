package com.rk.bt2.aspect;

import com.rk.bt2.entity.Ticket;
import com.rk.bt2.repository.FlightRepository;
import com.rk.bt2.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
@RequiredArgsConstructor
public class BusinessRuleAspect {

    private final TicketRepository ticketRepository;

    private final FlightRepository flightRepository;

    @Before("execution(* com.rk.bt2.service.TicketService.cancelTicket(..)) && args(ticketId)")
    public void preventCancelWithin24Hours(Long ticketId) {

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));

        Boolean within24Hours = flightRepository.isFlightWithin24Hours(ticket.getFlightId());

        if (Boolean.TRUE.equals(within24Hours)) {
            throw new RuntimeException("Cannot cancel ticket within 24 hours before departure");
        }
    }
}