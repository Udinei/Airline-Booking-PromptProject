package com.airlines.catalog.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import lombok.Getter;
/*
Create a public class RequestedSeatsNotAvailable that extends Runtime Exception
with member variable response entity and returns an
exception message e "Seats not available. Reservation could not be made"
*/
public class RequestedSeatsNotAvailable extends RuntimeException {
    @Getter
    private ResponseEntity<String> responseEntity;

    public RequestedSeatsNotAvailable() {
        super("No seats available. Reservation could not be made.");
        this.responseEntity = ResponseEntity.status(HttpStatus.BAD_REQUEST).body(this.getMessage());
    }
}
