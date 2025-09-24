package com.airlines.catalog.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "reservation")
@Data
@NoArgsConstructor
public class Reservation {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "booking_reference")
    private Long bookingReference;
    
    @Column(name = "passenger_id", nullable = false)
    private Long passengerId;
    
    @Column(name = "flight_id", nullable = false)
    private Long flightId;
    
    @Column(name = "reservation_date", nullable = false)
    private LocalDate reservationDate;
    
    @Column(name = "reservation_time", nullable = false)
    private LocalTime reservationTime;
    
    @Column(name = "reservation_status", nullable = false)
    private String reservationStatus;
    
    @Column(name = "travel_class", nullable = false)
    private String travelClass;
    
    @Column(name = "ticket_price", nullable = false)
    private Double ticketPrice;
    
    @Column(name = "currency_code", nullable = false)
    private String currencyCode;
    
    @Column(name = "payment_status", nullable = false)
    private String paymentStatus;
    
    @Column(name = "payment_mode", nullable = false)
    private String paymentMode;
    
    @Column(name = "contact_number", nullable = false)
    private String contactNumber;
    
    @Column(name = "contact_email", nullable = false)
    private String contactEmail;
    

}