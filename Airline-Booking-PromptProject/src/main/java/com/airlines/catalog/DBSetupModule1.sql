USE FlightReservationDB;

CREATE TABLE airport (
    airport_code VARCHAR(10) PRIMARY KEY,
    airport_name VARCHAR(100),
    airport_city VARCHAR(50),
    airport_locale VARCHAR(50)
);

INSERT INTO airport VALUES
('MIA', 'Miami International Airport', 'Miami', 'Florida, USA'),
('LAX', 'Los Angeles International Airport', 'Los Angeles', 'California, USA'),
('LHR', 'London Heathrow Airport', 'London', 'England, UK'),
('CDG', 'Charles de Gaulle Airport', 'Paris', 'France');

CREATE TABLE flight (
    id INT PRIMARY KEY,
    departure_date DATE,
    departure_time TIME,
    departure_airport_code VARCHAR(10),
    arrival_date DATE,
    arrival_time TIME,
    arrival_airport_code VARCHAR(10),
    flight_number VARCHAR(20),
    flight_duration INT,
    ticket_price DECIMAL(10,2),
    ticket_currency VARCHAR(3),
    seat_capacity INT,
    seat_available INT,
    airline_name VARCHAR(50),
    number_of_stops INT,
    FOREIGN KEY (departure_airport_code) REFERENCES airport(airport_code),
    FOREIGN KEY (arrival_airport_code) REFERENCES airport(airport_code)
);

