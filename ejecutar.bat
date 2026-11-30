@echo off
REM Compila y ejecuta la aplicación en Windows (requiere JDK 11 o superior en el PATH)
cd /d "%~dp0"
if not exist bin mkdir bin
dir /s /b src\*.java > fuentes.txt
javac -encoding UTF-8 -cp "lib\sqlite-jdbc-3.47.1.0.jar" -d bin @fuentes.txt
if errorlevel 1 (
    echo Hubo errores de compilacion.
    pause
    exit /b 1
)
del fuentes.txt
java -cp "bin;lib\sqlite-jdbc-3.47.1.0.jar" cafeteria.App
