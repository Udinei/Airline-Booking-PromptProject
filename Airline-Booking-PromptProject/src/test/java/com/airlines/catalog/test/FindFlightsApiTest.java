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
public class FindFlightsApiTest {

    @LocalServerPort
    private int port;
    String validToken = "Bearer test-valid-token";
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
    public void testAuthenticationWithTestToken() {
        String url = getBaseUrl() + "?departureDate=2023-08-01&departureAirportCode=XXX&arrivalAirportCode=YYY";

        HttpEntity<String> entity = new HttpEntity<>(createHeaders(validToken));

        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, entity, String.class);

        // Test token should fail authentication
        assertEquals(HttpStatus.FORBIDDEN, response.getStatusCode());
    }

    @Test
    public void testInvalidToken() {
        String url = getBaseUrl() + "?departureDate=2023-08-01&departureAirportCode=MIA&arrivalAirportCode=LAX";
        HttpEntity<String> entity = new HttpEntity<>(createHeaders("invalid-jwt-token"));

        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, entity, String.class);

        // Invalid token should return FORBIDDEN
        assertEquals(HttpStatus.FORBIDDEN, response.getStatusCode());
    }

    @Test
    public void testMissingAuthorizationHeader() {
        String url = getBaseUrl() + "?departureDate=2023-08-01&departureAirportCode=MIA&arrivalAirportCode=LAX";
        HttpEntity<String> entity = new HttpEntity<>(new HttpHeaders());

        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, entity, String.class);

        // Missing authorization should return FORBIDDEN or BAD_REQUEST
        assertTrue(response.getStatusCode() == HttpStatus.FORBIDDEN ||
                  response.getStatusCode() == HttpStatus.BAD_REQUEST ||
                  response.getStatusCode() == HttpStatus.UNAUTHORIZED);
    }
}