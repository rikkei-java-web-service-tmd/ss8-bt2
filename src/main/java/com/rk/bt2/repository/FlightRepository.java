package com.rk.bt2.repository;

import com.rk.bt2.entity.Flight;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface FlightRepository extends JpaRepository<Flight, Long> {

    Optional<Flight> findByFlightNumber(String flightNumber);

    @Modifying
    @Transactional
    @Query("""
        UPDATE Flight f
        SET f.availableSeats = f.availableSeats - 1
        WHERE f.flightNumber = :flightNumber
        AND f.availableSeats > 0
    """)
    int decreaseAvailableSeat(@Param("flightNumber") String flightNumber);

    @Modifying
    @Transactional
    @Query("""
        UPDATE Flight f
        SET f.availableSeats = f.availableSeats + 1
        WHERE f.id = :flightId
    """)
    int increaseAvailableSeat(@Param("flightId") Long flightId);

    @Query(value = """
        SELECT CASE
            WHEN TIMESTAMPDIFF(HOUR, NOW(), departure_time) < 24
            THEN true
            ELSE false
        END
        FROM flights
        WHERE id = :flightId
    """, nativeQuery = true)
    Boolean isFlightWithin24Hours(@Param("flightId") Long flightId);
}