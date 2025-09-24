package com.airlines.catalog.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import java.math.BigDecimal;

@Entity
@Table(name = "flight")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Flight {
    
    @Id
    private Long id;
    
    @Column(name = "departure_date")
    private String departureDate;
    
    @Column(name = "departure_time")
    private String departureTime;
    
    @Column(name = "departure_airport_code")
    private String departureAirportCode;
    
    @Column(name = "arrival_date")
    private String arrivalDate;
    
    @Column(name = "arrival_time")
    private String arrivalTime;
    
    @Column(name = "arrival_airport_code")
    private String arrivalAirportCode;
    
    @Column(name = "flight_number")
    private String flightNumber;
    
    @Column(name = "flight_duration")
    private Integer flightDuration;
    
    @Column(name = "ticket_price")
    private BigDecimal ticketPrice;
    
    @Column(name = "ticket_currency")
    private String ticketCurrency;
    
    @Column(name = "seat_capacity")
    private Integer seatCapacity;
    
    @Column(name = "seat_available")
    private Integer seatAvailable;
    
    @Column(name = "airline_name")
    private String airlineName;
    
    @Column(name = "number_of_stops")
    private Integer numberOfStops;
    
    @ManyToOne
    @JoinColumn(name = "departure_airport_code", insertable = false, updatable = false)
    private Airport departureAirport;
    
    @ManyToOne
    @JoinColumn(name = "arrival_airport_code", insertable = false, updatable = false)
    private Airport arrivalAirport;
    

}