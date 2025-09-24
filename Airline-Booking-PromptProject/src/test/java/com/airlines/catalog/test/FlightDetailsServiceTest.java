package com.airlines.catalog.test;

import com.airlines.catalog.dto.FlightDetails;
import com.airlines.catalog.repository.AirportRepository;
import com.airlines.catalog.repository.FlightRepository;
import com.airlines.catalog.service.FlightDetailsService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestPropertySource(locations = "classpath:application.properties")
public class FlightDetailsServiceTest {

    @Autowired
    private FlightDetailsService flightDetailsService;

    @Autowired
    private FlightRepository flightRepository;

    @Autowired
    private AirportRepository airportRepository;

    @Test
    public void testNoFlightsFound() {
        List<FlightDetails> result = flightDetailsService.findFlights(
                "2023-08-01", "XXX", "YYY", flightRepository, airportRepository);
        
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    public void testOneFlightFound() {
        List<FlightDetails> result = flightDetailsService.findFlights(
                "2023-08-02", "LHR", "CDG", flightRepository, airportRepository);
        
        assertNotNull(result);
        assertEquals(1, result.size());
        
        FlightDetails flightDetails = result.get(0);
        assertEquals("2023-08-02", flightDetails.getDepartureDate());
        assertEquals("LHR", flightDetails.getDepartureAirportCode());
        assertEquals("CDG", flightDetails.getArrivalAirportCode());
        assertEquals("FL204", flightDetails.getFlightNumber());
    }

    @Test
    public void testMultipleFlightsFound() {
        List<FlightDetails> result = flightDetailsService.findFlights(
                "2023-08-01", "MIA", "LAX", flightRepository, airportRepository);
        
        assertNotNull(result);
        assertEquals(2, result.size());
        
        for (FlightDetails flightDetails : result) {
            assertEquals("2023-08-01", flightDetails.getDepartureDate());
            assertEquals("MIA", flightDetails.getDepartureAirportCode());
            assertEquals("LAX", flightDetails.getArrivalAirportCode());
            assertNotNull(flightDetails.getFlightNumber());
        }
        
        // Verify specific flight numbers
        assertTrue(result.stream().anyMatch(f -> "FL100".equals(f.getFlightNumber())));
        assertTrue(result.stream().anyMatch(f -> "FL102".equals(f.getFlightNumber())));
    }



    @Test
    public void testInvalidParameters() {
        assertThrows(IllegalArgumentException.class, () -> {
            flightDetailsService.findFlights(null, "MIA", "LAX", flightRepository, airportRepository);
        });
        
        assertThrows(IllegalArgumentException.class, () -> {
            flightDetailsService.findFlights("2023-08-01", null, "LAX", flightRepository, airportRepository);
        });
        
        assertThrows(IllegalArgumentException.class, () -> {
            flightDetailsService.findFlights("2023-08-01", "MIA", null, flightRepository, airportRepository);
        });
        

    }
}