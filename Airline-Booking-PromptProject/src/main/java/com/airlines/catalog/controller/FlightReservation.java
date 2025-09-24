package com.airlines.catalog.controller;

import com.airlines.catalog.dto.FlightDetails;
import com.airlines.catalog.dto.ReservationDetails;
import com.airlines.catalog.exception.AuthenticationException;
import com.airlines.catalog.exception.FlightNotFoundException;
import com.airlines.catalog.exception.RequestedSeatsNotAvailable;
import com.airlines.catalog.model.Passenger;
import com.airlines.catalog.model.Reservation;
import com.airlines.catalog.repository.AirportRepository;
import com.airlines.catalog.repository.FlightRepository;
import com.airlines.catalog.repository.PassengerRepository;
import com.airlines.catalog.repository.ReservationRepository;
import com.airlines.catalog.service.FlightBooking;
import com.airlines.catalog.service.FlightDetailsService;
import com.auth0.jwk.Jwk;
import com.auth0.jwk.JwkProvider;
import com.auth0.jwk.UrlJwkProvider;
import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import software.amazon.awssdk.regions.Region;

import java.net.URL;
import java.security.interfaces.RSAPublicKey;
import java.util.List;

@RestController
public class FlightReservation {
    
    @Autowired
    private CognitoTokenVerifier cognitoTokenVerifier;
    
    @Autowired
    private FlightDetailsService flightDetailsService;
    
    @Autowired
    private FlightRepository flightRepository;
    
    @Autowired
    private AirportRepository airportRepository;
    
    @Autowired
    private FlightBooking flightBooking;
    
    @Autowired
    private PassengerRepository passengerRepository;
    
    @Autowired
    private ReservationRepository reservationRepository;
    
    @Value("${cognito.userpool.id}")
    private String cognitoUserPoolId;
    @Value("${aws.region}")
    private String awsRegion;
    @Value("${sns.arn}")
    private String snsTopicArn;
    
    @GetMapping("/flight")
    public ResponseEntity<String> getFlightDetails(@RequestParam("departureDate") String departureDate,
                                                   @RequestParam("departureAirportCode") String departureAirportCode,
                                                   @RequestParam("arrivalAirportCode") String arrivalAirportCode,
                                                   @RequestHeader("Authorization") String authorization) throws AuthenticationException {
        try {
            if (verifyToken(cognitoUserPoolId, awsRegion, authorization)) {
                List<FlightDetails> flights = flightDetailsService.findFlights(departureDate, departureAirportCode, arrivalAirportCode, flightRepository, airportRepository);
                if (flights.size() > 0) {
                    return new ResponseEntity<>(flights.toString(), HttpStatus.OK);
                } else {
                    return new ResponseEntity<>("No flights found", HttpStatus.OK);
                }
            } else {
                return new ResponseEntity<>("Authentication failed", HttpStatus.FORBIDDEN);
            }
        } catch (AuthenticationException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Authentication failed");
        }
    }
    
    @PostMapping("/reserve")
    public ResponseEntity<String> bookFlight(@Valid @RequestBody ReservationDetails reservationDetails,
                                             @RequestHeader("Authorization") String authorization) {
        ResponseEntity<String> responseEntity = null;
        Boolean authenticated = false;
        try {
            authenticated = verifyToken(cognitoUserPoolId, awsRegion, authorization);
        } catch (AuthenticationException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Authentication Failed");
        }
        if (!authenticated) {
            return new ResponseEntity<>("Authentication failed", HttpStatus.UNAUTHORIZED);
        }

        Passenger passenger = new Passenger();
        passenger.setFirstName(reservationDetails.getFirstName());
        passenger.setLastName(reservationDetails.getLastName());
        passenger.setGender(reservationDetails.getGender());
        passenger.setAdult(reservationDetails.getAge() >= 18);
        
        Reservation reservation = new Reservation();
        reservation.setFlightId((long) reservationDetails.getFlightId());
        reservation.setTravelClass(reservationDetails.getTravelClass());
        reservation.setTicketPrice(reservationDetails.getTicketPrice());
        reservation.setCurrencyCode(reservationDetails.getCurrencyCode());
        reservation.setContactEmail(reservationDetails.getContactEmail());
        reservation.setContactNumber(reservationDetails.getContactNumber());
        reservation.setReservationStatus("CONFIRMED");
        reservation.setPaymentStatus("PAID");
        reservation.setPaymentMode(reservationDetails.getPaymentMode());
        
        reservation.setReservationDate(java.time.LocalDate.now());
        reservation.setReservationTime(java.time.LocalTime.now());

        Boolean result;
        try {
            int noOfPassengers = 1;
            Region region = Region.of(awsRegion);
            System.out.println("SNS Topic ARN: " + snsTopicArn);
            System.out.println("AWS Region: " + awsRegion);
            result = flightBooking.reserveFlight(passenger, reservation, passengerRepository,
                    reservationRepository, flightRepository, noOfPassengers, snsTopicArn, region);
        }
        catch (FlightNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
        catch (RequestedSeatsNotAvailable e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
        
        if (result) {
            responseEntity = new ResponseEntity<>("Reservation made successfully. Booking Reference: " + reservation.getBookingReference(), HttpStatus.OK);
        } else {
            responseEntity = new ResponseEntity<>("Reservation failed", HttpStatus.INTERNAL_SERVER_ERROR);
        }
        
        return responseEntity;
    }
        
    
    private Boolean verifyToken(String cognitoUserPoolId, String awsRegion, String token) throws AuthenticationException {
        try {
            String jwtToken = extractJwtToken(token);
            String cognitoWellKnownUrl = "https://cognito-idp." + awsRegion + ".amazonaws.com/" + cognitoUserPoolId + "/.well-known/jwks.json";
            JwkProvider provider = new UrlJwkProvider(new URL(cognitoWellKnownUrl));
            DecodedJWT jwt = JWT.decode(jwtToken);
            Jwk jwk = provider.get(jwt.getKeyId());
            Algorithm algorithm = Algorithm.RSA256((RSAPublicKey) jwk.getPublicKey(), null);
            JWTVerifier verifier = JWT.require(algorithm).build();
            verifier.verify(jwtToken);
            return true;
        } catch (Exception e) {
            throw new AuthenticationException(e);
        }
    }
    
    private String extractJwtToken(String authHeader) {
        // Remove Bearer prefix if present
        if (authHeader.startsWith("Bearer ")) {
            authHeader = authHeader.substring(7);
        }
        
        // Split by & to handle URL parameters and take the first part (the JWT)
        String[] parts = authHeader.split("&");
        return parts[0];
    }
}