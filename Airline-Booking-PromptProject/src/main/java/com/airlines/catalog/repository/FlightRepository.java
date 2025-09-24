package com.airlines.catalog.repository;

import com.airlines.catalog.model.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FlightRepository extends JpaRepository<Flight, Long> {
    
    Iterable<Flight> findByDepartureDateAndDepartureAirportCodeAndArrivalAirportCode(
            String departureDate, String departureAirportCode, String arrivalAirportCode);
}