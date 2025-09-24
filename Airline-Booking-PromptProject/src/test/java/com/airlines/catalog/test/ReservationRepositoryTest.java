package com.airlines.catalog.test;

import com.airlines.catalog.model.Passenger;
import com.airlines.catalog.model.Reservation;
import com.airlines.catalog.repository.PassengerRepository;
import com.airlines.catalog.repository.ReservationRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.test.context.jdbc.Sql;
import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Transactional
class ReservationRepositoryTest {

    @Autowired
    private ReservationRepository reservationRepository;
    
    @Autowired
    private PassengerRepository passengerRepository;

    @Test
    void testCreateReservation() {
        // Create passenger first
        Passenger passenger = new Passenger();
        passenger.setAdult(true);
        passenger.setGender("Male");
        passenger.setFirstName("John");
        passenger.setLastName("Doe");
        Passenger savedPassenger = passengerRepository.save(passenger);
        
        Reservation reservation = new Reservation();
        reservation.setPassengerId(savedPassenger.getPassengerId());
        reservation.setFlightId(1L);
        reservation.setReservationDate(LocalDate.now());
        reservation.setReservationTime(LocalTime.now());
        reservation.setReservationStatus("CONFIRMED");
        reservation.setTravelClass("ECONOMY");
        reservation.setTicketPrice(299.99);
        reservation.setCurrencyCode("USD");
        reservation.setPaymentStatus("PAID");
        reservation.setPaymentMode("CREDIT_CARD");
        reservation.setContactNumber("+1234567890");
        reservation.setContactEmail("test@example.com");

        Reservation savedReservation = reservationRepository.save(reservation);

        assertNotNull(savedReservation);
        assertNotNull(savedReservation.getBookingReference());
        assertEquals(savedPassenger.getPassengerId(), savedReservation.getPassengerId());
        assertEquals(1L, savedReservation.getFlightId());
        assertEquals("CONFIRMED", savedReservation.getReservationStatus());
        assertEquals("ECONOMY", savedReservation.getTravelClass());
        assertEquals(299.99, savedReservation.getTicketPrice());
        assertEquals("USD", savedReservation.getCurrencyCode());
        assertEquals("PAID", savedReservation.getPaymentStatus());
        assertEquals("CREDIT_CARD", savedReservation.getPaymentMode());
        assertEquals("+1234567890", savedReservation.getContactNumber());
        assertEquals("test@example.com", savedReservation.getContactEmail());
    }


    @Test
    public void testCreateBusinessClassReservation() {
        // Create passenger first
        Passenger passenger = new Passenger();
        passenger.setAdult(false);
        passenger.setGender("Female");
        passenger.setFirstName("Jane");
        passenger.setLastName("Smith");
        Passenger savedPassenger = passengerRepository.save(passenger);
        
        Reservation reservation = new Reservation();
        reservation.setPassengerId(savedPassenger.getPassengerId());
        reservation.setFlightId(2L);
        reservation.setReservationDate(LocalDate.parse("2024-12-20"));
        reservation.setReservationTime(LocalTime.parse("14:45"));
        reservation.setReservationStatus("PENDING");
        reservation.setTravelClass("BUSINESS");
        reservation.setTicketPrice(899.50);
        reservation.setCurrencyCode("EUR");
        reservation.setPaymentStatus("PENDING");
        reservation.setPaymentMode("DEBIT_CARD");
        reservation.setContactNumber("+9876543210");
        reservation.setContactEmail("business@example.com");

        Reservation savedReservation = reservationRepository.save(reservation);

        assertNotNull(savedReservation);
        assertNotNull(savedReservation.getBookingReference());
        assertEquals(savedPassenger.getPassengerId(), savedReservation.getPassengerId());
        assertEquals(2L, savedReservation.getFlightId());
        assertEquals("BUSINESS", savedReservation.getTravelClass());
        assertEquals(899.50, savedReservation.getTicketPrice());
        assertEquals("EUR", savedReservation.getCurrencyCode());
        assertEquals("PENDING", savedReservation.getPaymentStatus());
    }
}
