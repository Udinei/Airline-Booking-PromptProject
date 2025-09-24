@echo off
echo Gerando projeto Spring Boot usando Spring Initializr...

curl -G https://start.spring.io/starter.zip ^
  -d type=maven-project ^
  -d language=java ^
  -d bootVersion=3.2.2 ^
  -d baseDir=airline-booking-new ^
  -d groupId=com.airlines.catalog ^
  -d artifactId=airline-booking ^
  -d name=airline-booking ^
  -d description="Flight Booking System" ^
  -d packageName=com.airlines.catalog ^
  -d packaging=jar ^
  -d javaVersion=21 ^
  -d dependencies=web,data-jpa,mysql,lombok,validation ^
  -o airline-booking-new.zip

echo Extraindo projeto...
powershell -command "Expand-Archive -Path airline-booking-new.zip -DestinationPath . -Force"

echo Projeto Spring Boot gerado com sucesso!
echo Localização: airline-booking-new/
pause