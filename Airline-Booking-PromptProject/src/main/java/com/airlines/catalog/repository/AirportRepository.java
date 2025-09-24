package com.airlines.catalog.repository;

import com.airlines.catalog.model.Airport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AirportRepository extends JpaRepository<Airport, String> {
    
    Airport findByAirportCode(String airportCode);
}
