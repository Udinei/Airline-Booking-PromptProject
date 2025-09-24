@echo off
echo Baixando MySQL Workbench...

set URL=https://dev.mysql.com/get/Downloads/MySQLGUITools/mysql-workbench-community-8.0.36-winx64.msi
set FILE=mysql-workbench-installer.msi

echo Fazendo download do MySQL Workbench...
powershell -command "Invoke-WebRequest -Uri '%URL%' -OutFile '%FILE%'"

echo Executando instalador...
start /wait %FILE%

echo Limpando arquivo temporário...
del %FILE%

echo MySQL Workbench instalado com sucesso!
pause