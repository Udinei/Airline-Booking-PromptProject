package com.airlines.catalog.service;

import com.airlines.catalog.dto.FlightDetails;
import com.airlines.catalog.model.Airport;
import com.airlines.catalog.model.Flight;
import com.airlines.catalog.repository.AirportRepository;
import com.airlines.catalog.repository.FlightRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class FlightDetailsService {

    public List<FlightDetails> findFlights(String departureDate, String departureAirportCode, 
                                         String arrivalAirportCode, FlightRepository flightRepository, 
                                         AirportRepository airportRepository) {
        
        // Validate input parameters
        if (departureDate == null || departureDate.trim().isEmpty() ||
            departureAirportCode == null || departureAirportCode.trim().isEmpty() ||
            arrivalAirportCode == null || arrivalAirportCode.trim().isEmpty()) {
            throw new IllegalArgumentException("All parameters must be provided");
        }

        // Get all available flights
        Iterable<Flight> flights = flightRepository.findByDepartureDateAndDepartureAirportCodeAndArrivalAirportCode(
                departureDate, departureAirportCode, arrivalAirportCode);

        List<FlightDetails> flightDetailsList = new ArrayList<>();

        // For each available flight, get airport details and create FlightDetails
        for (Flight flight : flights) {
            Airport departureAirport = airportRepository.findByAirportCode(flight.getDepartureAirportCode());
            Airport arrivalAirport = airportRepository.findByAirportCode(flight.getArrivalAirportCode());

            FlightDetails flightDetails = new FlightDetails();
            
            // Copy flight data
            flightDetails.setId(flight.getId().intValue());
            flightDetails.setDepartureDate(flight.getDepartureDate());
            flightDetails.setDepartureTime(flight.getDepartureTime());
            flightDetails.setDepartureAirportCode(flight.getDepartureAirportCode());
            flightDetails.setArrivalDate(flight.getArrivalDate());
            flightDetails.setArrivalTime(flight.getArrivalTime());
            flightDetails.setArrivalAirportCode(flight.getArrivalAirportCode());
            flightDetails.setFlightNumber(flight.getFlightNumber());
            flightDetails.setFlightDuration(flight.getFlightDuration());
            flightDetails.setTicketPrice(flight.getTicketPrice());
            flightDetails.setTicketCurrency(flight.getTicketCurrency());
            flightDetails.setSeatAvailable(flight.getSeatAvailable());
            flightDetails.setAirlineName(flight.getAirlineName());
            flightDetails.setNumberOfStops(flight.getNumberOfStops());

            // Set departure airport details
            if (departureAirport != null) {
                flightDetails.setDepartureAirportName(departureAirport.getAirportName());
                flightDetails.setDepartureAirportCity(departureAirport.getAirportCity());
                flightDetails.setDepartureAirportLocale(departureAirport.getAirportLocale());
            }

            // Set arrival airport details
            if (arrivalAirport != null) {
                flightDetails.setArrivalAirportName(arrivalAirport.getAirportName());
                flightDetails.setArrivalAirportCity(arrivalAirport.getAirportCity());
                flightDetails.setArrivalAirportLocale(arrivalAirport.getAirportLocale());
            }

            flightDetailsList.add(flightDetails);
        }

        return flightDetailsList;
    }
}