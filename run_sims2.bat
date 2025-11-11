@echo off
echo Starting SIMS2 - Student Information Management System...
echo.

REM Check if Java is installed
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo Error: Java is not installed or not in PATH
    echo Please install Java 8 or higher and try again
    pause
    exit /b 1
)

REM Check if MySQL JDBC driver exists
if not exist "lib\mysql-connector-j-9.4.0.jar" (
    echo Error: MySQL JDBC driver not found
    echo Please ensure mysql-connector-j-9.4.0.jar is in the lib folder
    pause
    exit /b 1
)

REM Create uploads directory if it doesn't exist
if not exist "uploads" mkdir uploads

REM Compile Java files if needed
if not exist "build\classes" mkdir build\classes
echo Compiling Java files...
javac -cp "lib\*" -d build\classes src\*.java
if %errorlevel% neq 0 (
    echo Error: Compilation failed
    pause
    exit /b 1
)

REM Run the application
echo Starting SIMS2...
java -cp "build\classes;lib\*" SIMS2

pause
