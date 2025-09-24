package com.airlines.catalog.test;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({
    AirportRepositoryTest.class,
    FlightRepositoryTest.class,
    FlightDetailsServiceTest.class,
   // PassengerRepositoryTest.class,
   // ReservationRepositoryTest.class,
   // FlightBookingServiceTest.class,
    FindFlightsApiTest.class,
    FlightDetailsApiTest.class,
   // ReserveFlightApiTest.class
})
public class AllTestsSuite {
}