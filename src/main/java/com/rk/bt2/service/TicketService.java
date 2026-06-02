package com.rk.bt2.service;

import com.rk.bt2.dto.TicketResponse;

public interface TicketService {

    TicketResponse bookTicket(
            String flightNumber,
            String passengerName
    );

    void cancelTicket(Long ticketId);
}