package com.rk.bt2.service;

import com.rk.bt2.dto.TicketResponse;
import com.rk.bt2.entity.Flight;
import com.rk.bt2.entity.Ticket;
import com.rk.bt2.repository.FlightRepository;
import com.rk.bt2.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TicketServiceImpl implements TicketService {

    private final FlightRepository flightRepository;

    private final TicketRepository ticketRepository;

    @Override
    public TicketResponse bookTicket(
            String flightNumber,
            String passengerName
    ) {

        Flight flight = flightRepository.findByFlightNumber(flightNumber)
                .orElseThrow(() -> new RuntimeException("Flight not found"));

        int updated = flightRepository.decreaseAvailableSeat(flightNumber);

        if (updated == 0) {
            throw new RuntimeException("No available seats");
        }

        Ticket ticket = Ticket.builder()
                .passengerName(passengerName)
                .flightId(flight.getId())
                .status("BOOKED")
                .build();

        Ticket savedTicket = ticketRepository.save(ticket);

        return TicketResponse.builder()
                .ticketId(savedTicket.getId())
                .passengerName(savedTicket.getPassengerName())
                .flightNumber(flight.getFlightNumber())
                .status(savedTicket.getStatus())
                .build();
    }

    @Override
    public void cancelTicket(Long ticketId) {

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));

        if ("CANCELED".equalsIgnoreCase(ticket.getStatus())) {
            throw new RuntimeException("Ticket already canceled");
        }

        ticket.setStatus("CANCELED");

        ticketRepository.save(ticket);

        flightRepository.increaseAvailableSeat(ticket.getFlightId());
    }
}