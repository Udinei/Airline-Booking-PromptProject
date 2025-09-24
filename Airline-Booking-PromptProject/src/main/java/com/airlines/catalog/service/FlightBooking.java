package com.airlines.catalog.service;


import com.airlines.catalog.exception.FlightNotFoundException;
import com.airlines.catalog.exception.RequestedSeatsNotAvailable;
import com.airlines.catalog.model.Flight;
import com.airlines.catalog.model.Passenger;
import com.airlines.catalog.model.Reservation;
import com.airlines.catalog.repository.FlightRepository;
import com.airlines.catalog.repository.PassengerRepository;
import com.airlines.catalog.repository.ReservationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.sns.SnsClient;
import software.amazon.awssdk.services.sns.model.PublishRequest;
import software.amazon.awssdk.services.sns.model.PublishResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Optional;

@Service
public class FlightBooking {

    @Transactional
    public Boolean reserveFlight(Passenger passenger, Reservation reservation, 
                               PassengerRepository passengerRepository,
                               ReservationRepository reservationRepository,
                               FlightRepository flightresultsRepository,
                               int numberOfPassengers, String topicArn, Region region) {
        try {
            System.out.println("Searching for flight ID: " + reservation.getFlightId());
            // Get flight details
            Optional<Flight> flightOpt = flightresultsRepository.findById(reservation.getFlightId());
            if (flightOpt.isEmpty()) {
                System.out.println("Flight not found with ID: " + reservation.getFlightId());
                throw new FlightNotFoundException(reservation.getFlightId());
            }
            System.out.println("Flight found: " + flightOpt.get().getFlightNumber());
            
            Flight flight = flightOpt.get();
            int availableSeats = flight.getSeatAvailable();
            
            // Check seat availability
            if (availableSeats < numberOfPassengers) {
                throw new RequestedSeatsNotAvailable();
            }
            
            // Update available seats
            flight.setSeatAvailable(availableSeats - numberOfPassengers);
            flightresultsRepository.save(flight);
            
            // Save passenger and get ID
            Passenger savedPassenger = passengerRepository.save(passenger);
            
            // Update reservation with passenger ID
            reservation.setPassengerId(savedPassenger.getPassengerId());
            
            // Save reservation
            Reservation savedReservation = reservationRepository.save(reservation);
            
            // Send message
            ObjectMapper mapper = new ObjectMapper();
            mapper.findAndRegisterModules();
            String reservationJson = mapper.writeValueAsString(savedReservation);
            sendMessage(reservationJson, topicArn, region);
            
            return true;
        } catch (FlightNotFoundException | RequestedSeatsNotAvailable e) {
            throw e;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public void sendMessage(String message, String snsArn, Region awsRegion) {
        try {
            if (snsArn == null || snsArn.isEmpty()) {
                System.out.println("SNS ARN is null or empty. Email notification will not be sent.");
                return;
            }
            
            System.out.println("Sending SNS message to: " + snsArn);
            System.out.println("Message content: " + message);
            
            SnsClient snsClient = SnsClient.builder()
                    .region(awsRegion)
                    .build();
            
            PublishRequest request = PublishRequest.builder()
                    .topicArn(snsArn)
                    .message(message)
                    .build();
            
            PublishResponse response = snsClient.publish(request);
            System.out.println("SNS message sent successfully. MessageId: " + response.messageId());
            snsClient.close();
        } catch (Exception e) {
            System.err.println("Failed to send SNS message: " + e.getMessage());
            e.printStackTrace();
        }
    }
}



















