@echo off
echo Gerando projeto Spring Boot...

mvn archetype:generate ^
  -DgroupId=com.airlines.catalog ^
  -DartifactId=airline-booking ^
  -DarchetypeArtifactId=maven-archetype-quickstart ^
  -DinteractiveMode=false

echo Projeto gerado com sucesso!
pause