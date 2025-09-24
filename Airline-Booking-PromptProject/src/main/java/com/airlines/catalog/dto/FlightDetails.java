package com.airlines.catalog.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FlightDetails {

    private Integer id;
    private String departureDate;
    private String departureTime;
    private String departureAirportCode;
    private String arrivalDate;
    private String arrivalTime;
    private String arrivalAirportCode;
    private String flightNumber;
    private Integer flightDuration;
    private BigDecimal ticketPrice;
    private String ticketCurrency;
    private Integer seatAvailable;
    private String airlineName;
    private Integer numberOfStops;

    // Departure airport attributes
    private String departureAirportName;
    private String departureAirportCity;
    private String departureAirportLocale;

    // Arrival airport attributes
    private String arrivalAirportName;
    private String arrivalAirportCity;
    private String arrivalAirportLocale;

    @Override
    public String toString() {
        return "FlightDetails{" +
                "id=" + id +
                ", departureDate='" + departureDate + '\'' +
                ", departureTime='" + departureTime + '\'' +
                ", departureAirportCode='" + departureAirportCode + '\'' +
                ", arrivalDate='" + arrivalDate + '\'' +
                ", arrivalTime='" + arrivalTime + '\'' +
                ", arrivalAirportCode='" + arrivalAirportCode + '\'' +
                ", flightNumber='" + flightNumber + '\'' +
                ", flightDuration=" + flightDuration +
                ", ticketPrice=" + ticketPrice +
                ", ticketCurrency='" + ticketCurrency + '\'' +
                ", seatAvailable=" + seatAvailable +
                ", airlineName='" + airlineName + '\'' +
                ", numberOfStops=" + numberOfStops +
                ", departureAirportName='" + departureAirportName + '\'' +
                ", departureAirportCity='" + departureAirportCity + '\'' +
                ", departureAirportLocale='" + departureAirportLocale + '\'' +
                ", arrivalAirportName='" + arrivalAirportName + '\'' +
                ", arrivalAirportCity='" + arrivalAirportCity + '\'' +
                ", arrivalAirportLocale='" + arrivalAirportLocale + '\'' +
                '}';
    }

}
