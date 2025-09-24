@echo off
echo Executando testes individuais...

cd /d "c:\Users\Administrator\Downloads\AppCodeArchive\Airline-Booking-PromptProject"

echo ========================================
echo Executando AirportRepositoryTest...
echo ========================================
java -cp "target\classes;target\test-classes" com.airlines.catalog.test.AirportRepositoryTest

echo ========================================
echo Executando FlightRepositoryTest...
echo ========================================
java -cp "target\classes;target\test-classes" com.airlines.catalog.test.FlightRepositoryTest

echo ========================================
echo Executando FlightDetailsServiceTest...
echo ========================================
java -cp "target\classes;target\test-classes" com.airlines.catalog.test.FlightDetailsServiceTest

echo ========================================
echo Todos os testes executados!
echo ========================================
pause