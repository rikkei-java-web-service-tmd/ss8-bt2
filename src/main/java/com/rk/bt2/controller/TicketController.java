package com.rk.bt2.controller;

import com.rk.bt2.dto.BookTicketRequest;
import com.rk.bt2.dto.TicketResponse;
import com.rk.bt2.service.TicketService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;

    @PostMapping("/book")
    public TicketResponse bookTicket(
            @Valid @RequestBody BookTicketRequest request
    ) {

        return ticketService.bookTicket(
                request.getFlightNumber(),
                request.getPassengerName()
        );
    }

    @PostMapping("/cancel/{ticketId}")
    public String cancelTicket(
            @PathVariable Long ticketId
    ) {

        ticketService.cancelTicket(ticketId);

        return "Ticket canceled successfully";
    }
}