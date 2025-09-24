package com.airlines.catalog.test;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.TestPropertySource;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestPropertySource(locations = "classpath:application.properties")
public class FlightDetailsApiTest {

    public static final String validToken = "eyJraWQiOiI3a3VWK3hCcXliQUV3cU5KQ0N3VFwveXVKcXE1Y3h6Ukhwa3ZVNWZETHpzdz0iLCJhbGciOiJSUzI1NiJ9.eyJhdF9oYXNoIjoiZTJjaHh6UGQtWmc4c3NHQmN0Q1d0ZyIsInN1YiI6IjE0YjhiNDQ4LWEwNDEtNzAyMy05OGUzLTZkYmYzNzYxZjU2NSIsImVtYWlsX3ZlcmlmaWVkIjp0cnVlLCJpc3MiOiJodHRwczpcL1wvY29nbml0by1pZHAudXMtZWFzdC0xLmFtYXpvbmF3cy5jb21cL3VzLWVhc3QtMV9MNWR0VUdWNDkiLCJjb2duaXRvOnVzZXJuYW1lIjoidWRpbmVpIiwiYXVkIjoiNmZrZXExdDBsbWRzZWM4NWQwY3QxbnVmZ2QiLCJldmVudF9pZCI6ImJlNDczYzAzLTJlOWQtNDA1OC05YmVmLWRhZGUyNTRkYzczMyIsInRva2VuX3VzZSI6ImlkIiwiYXV0aF90aW1lIjoxNzU4NDE1MTI2LCJuYW1lIjoiVWRpbmVpIiwiZXhwIjoxNzU4NDE4NzI2LCJpYXQiOjE3NTg0MTUxMjYsImp0aSI6Ijk4ZTFlMGFmLTIyZTgtNDYyMC1iMDY2LWU4YmRmNmU3YWQyNyIsImVtYWlsIjoidWRpbmVpc2lsdmFAZ21haWwuY29tIn0.QqBOSGYlq91ooptphDx3yCh_CjjllDlgN5SBqQXEfKcie9LqoljuRallHoapHxI2SYj8d1qBsNjy40B9TBJAsyTyXODYXJr6ZrBV11HPSi7p1J6dts0M0YtQELpVv9NsgeHW-TS3nWli7MjcZLWv2CbiTAweU-auwmBcJL2mGu2MyWcT9hTd6PLyibIjxSyvBgdTNrpmxTilmzFR7Cep5ptbpMDTyHvwOl9iaf0D93AHCHMTbJJGqIfD0PiuY0ndZXYtTT4NtkrLSwMyGhP4erZkJX1IaMwUYqqkJ6-TU3Em2i94s77YKOqceuSWyVREybY77Qctkrlf3Bn4-t3tgA";

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    private String getBaseUrl() {
        return "http://localhost:" + port + "/flight";
    }

    private HttpHeaders createHeaders(String token) {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", token);
        return headers;
    }

    @Test
    public void testNoFlightsFound() {
        String url = getBaseUrl() + "?departureDate=2023-08-01&departureAirportCode=XXX&arrivalAirportCode=YYY";
        HttpEntity<String> entity = new HttpEntity<>(createHeaders(validToken));
        
        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, entity, String.class);
        
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals("No flights found for the requested date, source and destination city", response.getBody());
    }

    @Test
    public void testOneFlightFound() {
        String url = getBaseUrl() + "?departureDate=2023-08-02&departureAirportCode=LHR&arrivalAirportCode=CDG";
        HttpEntity<String> entity = new HttpEntity<>(createHeaders(validToken));
        
        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, entity, String.class);
        
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().contains("FL204"));
    }

    @Test
    public void testMultipleFlightsFound() {
        String url = getBaseUrl() + "?departureDate=2023-08-01&departureAirportCode=MIA&arrivalAirportCode=LAX";
        HttpEntity<String> entity = new HttpEntity<>(createHeaders(validToken));
        
        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, entity, String.class);
        
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().contains("FL100"));
        assertTrue(response.getBody().contains("FL102"));
    }

    @Test
    public void testInvalidToken() {
        String url = getBaseUrl() + "?departureDate=2023-08-01&departureAirportCode=MIA&arrivalAirportCode=LAX";
        HttpEntity<String> entity = new HttpEntity<>(createHeaders("invalid-jwt-token"));
        
        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, entity, String.class);
        
        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
    }
}