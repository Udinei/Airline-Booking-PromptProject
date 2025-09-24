@echo off
echo Executando suite de testes...

cd /d "c:\Users\Administrator\Downloads\AppCodeArchive\Airline-Booking-PromptProject"

echo Compilando projeto...
javac -cp "target\classes;target\test-classes;%USERPROFILE%\.m2\repository\*" -d target\test-classes src\test\java\com\airlines\catalog\test\*.java

echo Executando testes...
java -cp "target\classes;target\test-classes;%USERPROFILE%\.m2\repository\*" org.junit.platform.console.ConsoleLauncher --select-class com.airlines.catalog.test.AllTestsSuite

pause