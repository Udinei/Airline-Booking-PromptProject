USE FlightReservationDB;

ALTER TABLE flight ADD COLUMN airline_name VARCHAR(50);
ALTER TABLE flight ADD COLUMN stops INT;

UPDATE flight SET airline_name = 'United Airlines' WHERE id < 100;

ALTER TABLE flight RENAME COLUMN stops TO number_of_stops;
