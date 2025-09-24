package com.airlines.catalog.test;

import com.airlines.catalog.model.Airport;
import com.airlines.catalog.repository.AirportRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestPropertySource(locations = "classpath:application.properties")
public class AirportRepositoryTest {

    @Autowired
    private AirportRepository airportRepository;

    @Test
    public void testFindByIdExistingEntity() {
        Optional<Airport> airport = airportRepository.findById("MIA");
        
        assertTrue(airport.isPresent());
        assertEquals("MIA", airport.get().getAirportCode());
    }


    @Test
    public void testFindByIdNonExistingEntity() {
        Optional<Airport> airport = airportRepository.findById("XXX");
        
        assertFalse(airport.isPresent());
    }

    @Test
    public void testFindAll() {
        List<Airport> airports = airportRepository.findAll();
        
        assertNotNull(airports);
        assertFalse(airports.isEmpty());
    }

    @Test
    public void testFindByAirportCodeExisting() {
        Airport airport = airportRepository.findByAirportCode("LAX");
        
        assertNotNull(airport);
        assertEquals("LAX", airport.getAirportCode());
    }

    @Test
    public void testFindByAirportCodeNonExisting() {
        Airport airport = airportRepository.findByAirportCode("XXX");
        
        assertNull(airport);
    }
}
