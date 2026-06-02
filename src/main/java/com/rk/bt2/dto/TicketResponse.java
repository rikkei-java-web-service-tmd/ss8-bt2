package com.rk.bt2.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TicketResponse {

    private Long ticketId;

    private String passengerName;

    private String flightNumber;

    private String status;
}