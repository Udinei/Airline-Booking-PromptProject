package com.airlines.catalog.test;

import com.airlines.catalog.model.Passenger;
import com.airlines.catalog.repository.PassengerRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class PassengerRepositoryTest {

    @Autowired
    private PassengerRepository passengerRepository;

    @Test
    void testCreatePassenger() {
        Passenger passenger = new Passenger();
        passenger.setAdult(true);
        passenger.setGender("Male");
        passenger.setFirstName("John");
        passenger.setLastName("Doe");

        Passenger savedPassenger = passengerRepository.save(passenger);

        assertNotNull(savedPassenger);
        assertNotNull(savedPassenger.getPassengerId());
        assertEquals("John", savedPassenger.getFirstName());
        assertEquals("Doe", savedPassenger.getLastName());
        assertEquals("Male", savedPassenger.getGender());
        assertTrue(savedPassenger.getAdult());
    }

    @Test
    public void testCreateFemalePassenger() {
        Passenger passenger = new Passenger();
        passenger.setAdult(false);
        passenger.setGender("Female");
        passenger.setFirstName("Jane");
        passenger.setLastName("Smith");

        Passenger savedPassenger = passengerRepository.save(passenger);

        assertNotNull(savedPassenger);
        assertNotNull(savedPassenger.getPassengerId());
        assertEquals(false, savedPassenger.getAdult());
        assertEquals("Female", savedPassenger.getGender());
        assertEquals("Jane", savedPassenger.getFirstName());
        assertEquals("Smith", savedPassenger.getLastName());
    }
}