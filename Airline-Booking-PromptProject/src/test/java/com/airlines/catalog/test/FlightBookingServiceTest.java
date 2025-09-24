package com.airlines.catalog.test;

import com.airlines.catalog.model.Airport;
import com.airlines.catalog.model.Flight;
import com.airlines.catalog.model.Passenger;
import com.airlines.catalog.model.Reservation;
import com.airlines.catalog.repository.AirportRepository;
import com.airlines.catalog.repository.FlightRepository;
import com.airlines.catalog.repository.PassengerRepository;
import com.airlines.catalog.repository.ReservationRepository;
import com.airlines.catalog.service.FlightBooking;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;
import software.amazon.awssdk.regions.Region;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class FlightBookingServiceTest {

    @Autowired
    private FlightBooking flightBooking;

    @Autowired
    private FlightRepository flightRepository;

    @Autowired
    private PassengerRepository passengerRepository;

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private AirportRepository airportRepository;

    private Flight testFlight;
    private Passenger testPassenger;
    private Reservation testReservation;

    @BeforeEach
    void setUp() {
        // Create test airports
        Airport departureAirport = new Airport("NYC", "John F. Kennedy International Airport", "New York", "US");
        Airport arrivalAirport = new Airport("LAX", "Los Angeles International Airport", "Los Angeles", "US");
        airportRepository.save(departureAirport);
        airportRepository.save(arrivalAirport);

        // Create test flight
        testFlight = new Flight();
        testFlight.setId(1L);
        testFlight.setDepartureDate("2024-12-25");
        testFlight.setDepartureTime("10:00");
        testFlight.setDepartureAirportCode("NYC");
        testFlight.setArrivalDate("2024-12-25");
        testFlight.setArrivalTime("14:00");
        testFlight.setArrivalAirportCode("LAX");
        testFlight.setFlightNumber("AA123");
        testFlight.setFlightDuration(240);
        testFlight.setTicketPrice(new BigDecimal("299.99"));
        testFlight.setTicketCurrency("USD");
        testFlight.setSeatCapacity(150);
        testFlight.setSeatAvailable(10);
        testFlight.setAirlineName("American Airlines");
        testFlight.setNumberOfStops(0);

        // Create test passenger
        testPassenger = new Passenger();
        testPassenger.setAdult(true);
        testPassenger.setGender("M");
        testPassenger.setFirstName("John");
        testPassenger.setLastName("Doe");

        // Create test reservation
        testReservation = new Reservation();
        testReservation.setFlightId(1L);
        testReservation.setReservationDate(LocalDate.now());
        testReservation.setReservationTime(LocalTime.now());
        testReservation.setReservationStatus("CONFIRMED");
        testReservation.setTravelClass("ECONOMY");
        testReservation.setTicketPrice(299.99);
        testReservation.setCurrencyCode("USD");
        testReservation.setPaymentStatus("PAID");
        testReservation.setPaymentMode("CREDIT_CARD");
        testReservation.setContactNumber("+1234567890");
        testReservation.setContactEmail("john.doe@email.com");
    }

    @Test
    void testReservationSuccess() {
        // Save flight to database
        flightRepository.save(testFlight);

        // Test successful reservation
        Boolean result = flightBooking.reserveFlight(
                testPassenger,
                testReservation,
                passengerRepository,
                reservationRepository,
                flightRepository,
                2,
                "arn:aws:sns:us-east-1:944103138401:reservation-success",
                Region.US_EAST_1
        );

        assertTrue(result);

        // Verify flight seats were updated
        Flight updatedFlight = flightRepository.findById(1L).orElse(null);
        assertNotNull(updatedFlight);
        assertEquals(8, updatedFlight.getSeatAvailable());
    }

    @Test
    void testReservationFailureDueToSeatNotAvailable() {
        // Set flight with limited seats
        testFlight.setSeatAvailable(1);
        flightRepository.save(testFlight);

        // Test reservation failure due to insufficient seats
        Boolean result = flightBooking.reserveFlight(
                testPassenger,
                testReservation,
                passengerRepository,
                reservationRepository,
                flightRepository,
                5, // Request more seats than available
                "arn:aws:sns:us-east-1:944103138401:reservation-success",
                Region.US_EAST_1
        );

        assertFalse(result);

        // Verify flight seats were not updated
        Flight unchangedFlight = flightRepository.findById(1L).orElse(null);
        assertNotNull(unchangedFlight);
        assertEquals(1, unchangedFlight.getSeatAvailable());
    }

    @Test
    void testReservationFailureDueToInvalidFlightId() {
        // Test reservation with non-existent flight ID
        testReservation.setFlightId(999L);

        Boolean result = flightBooking.reserveFlight(
                testPassenger,
                testReservation,
                passengerRepository,
                reservationRepository,
                flightRepository,
                2,
                "arn:aws:sns:us-east-1:944103138401:reservation-success",
                Region.US_EAST_1
        );

        assertFalse(result);
    }
}