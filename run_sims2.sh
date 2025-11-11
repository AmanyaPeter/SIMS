#!/bin/bash

echo "Starting SIMS2 - Student Information Management System..."
echo

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo "Error: Java is not installed or not in PATH"
    echo "Please install Java 8 or higher and try again"
    exit 1
fi

# Check if MySQL JDBC driver exists
if [ ! -f "lib/mysql-connector-j-9.4.0.jar" ]; then
    echo "Error: MySQL JDBC driver not found"
    echo "Please ensure mysql-connector-j-9.4.0.jar is in the lib folder"
    exit 1
fi

# Create uploads directory if it doesn't exist
mkdir -p uploads

# Create build directory if it doesn't exist
mkdir -p build/classes

# Compile Java files if needed
echo "Compiling Java files..."
javac -cp "lib/*" -d build/classes src/*.java
if [ $? -ne 0 ]; then
    echo "Error: Compilation failed"
    exit 1
fi

# Run the application
echo "Starting SIMS2..."
java -cp "build/classes:lib/*" SIMS2
