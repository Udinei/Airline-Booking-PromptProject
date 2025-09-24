package com.airlines.catalog.test;

import com.airlines.catalog.model.Flight;
import com.airlines.catalog.repository.FlightRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestPropertySource(locations = "classpath:application.properties")
public class FlightRepositoryTest {

    @Autowired
    private FlightRepository flightRepository;

    @Test
    public void testFindByIdExistingEntity() {
        Optional<Flight> flight = flightRepository.findById(1L);
        
        assertTrue(flight.isPresent());
        assertEquals(Integer.valueOf(1), flight.get().getId());
        assertEquals("FL100", flight.get().getFlightNumber());
    }

    @Test
    public void testFindByIdNonExistingEntity() {
        Optional<Flight> flight = flightRepository.findById(999L);
        
        assertFalse(flight.isPresent());
    }

    @Test
    public void testFindAll() {
        List<Flight> flights = flightRepository.findAll();
        
        assertNotNull(flights);
        assertFalse(flights.isEmpty());
        assertTrue(flights.size() >= 6);
    }

    @Test
    public void testFindByDepartureDateAndAirportCodes() {
        Iterable<Flight> flights = flightRepository.findByDepartureDateAndDepartureAirportCodeAndArrivalAirportCode(
                "2023-08-01", "MIA", "LAX");
        
        assertNotNull(flights);
        
        int count = 0;
        for (Flight flight : flights) {
            count++;
            assertEquals("2023-08-01", flight.getDepartureDate());
            assertEquals("MIA", flight.getDepartureAirportCode());
            assertEquals("LAX", flight.getArrivalAirportCode());
        }
        
        assertEquals(2, count);
    }

    @Test
    public void testFindByDepartureDateAndAirportCodesNoResults() {
        Iterable<Flight> flights = flightRepository.findByDepartureDateAndDepartureAirportCodeAndArrivalAirportCode(
                "2023-08-01", "XXX", "YYY");
        
        assertNotNull(flights);
        
        int count = 0;
        for (Flight flight : flights) {
            count++;
        }
        
        assertEquals(0, count);
    }
}