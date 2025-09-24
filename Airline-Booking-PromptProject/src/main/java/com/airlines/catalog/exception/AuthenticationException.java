package com.airlines.catalog.exception;

import com.auth0.jwt.exceptions.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class AuthenticationException extends RuntimeException {
    
    public AuthenticationException(Exception exception) {
        super(exception);
    }
    
    public static ResponseEntity<String> handleJwtException(Exception exception) {
        String message;
        
        if (exception instanceof TokenExpiredException) {
            message = "Token has expired";
        } else if (exception instanceof SignatureVerificationException) {
            message = "Invalid token signature";
        } else if (exception instanceof JWTDecodeException) {
            message = "Malformed token";
        } else if (exception instanceof JWTVerificationException) {
            message = "Token verification failed";
        } else {
            message = "Authentication failed";
        }
        
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(message);
    }
}