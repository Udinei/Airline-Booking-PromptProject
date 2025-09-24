package com.airlines.catalog.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class FlightNotFoundException extends RuntimeException {
    
    private ResponseEntity<String> responseEntity;
    
    public FlightNotFoundException(Long flightId) {
        super("No flights found for the flight id " + flightId);
        this.responseEntity = ResponseEntity.status(HttpStatus.NOT_FOUND).body(this.getMessage());
    }
    
    public ResponseEntity<String> getResponseEntity() {
        return responseEntity;
    }
}