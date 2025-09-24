package com.airlines.catalog.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
@Table(name = "airport")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Airport {
    
    @Id
    @Column(name = "airport_code")
    private String airportCode;
    
    @Column(name = "airport_name")
    private String airportName;
    
    @Column(name = "airport_city")
    private String airportCity;
    
    @Column(name = "airport_locale")
    private String airportLocale;

}
