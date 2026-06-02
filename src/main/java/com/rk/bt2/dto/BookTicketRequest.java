package com.rk.bt2.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookTicketRequest {

    @NotBlank(message = "Flight number must not be blank")
    private String flightNumber;

    @NotBlank(message = "Passenger name must not be blank")
    private String passengerName;
}