#!/bin/bash

echo "=========================================="
echo "Building Smart Mobility Platform"
echo "=========================================="

# Build Eureka Server
echo ""
echo "Building Eureka Server..."
cd eureka-server
mvn clean package -DskipTests
cd ..

# Build User Service
echo ""
echo "Building User Service..."
cd user-service
mvn clean package -DskipTests
cd ..

# Build Ride Service
echo ""
echo "Building Ride Service..."
cd ride-service
mvn clean package -DskipTests
cd ..

# Build Vehicle Service
echo ""
echo "Building Vehicle Service..."
cd vehicle-service
mvn clean package -DskipTests
cd ..

# Build Payment Service
echo ""
echo "Building Payment Service..."
cd payment-service
mvn clean package -DskipTests
cd ..

echo ""
echo "=========================================="
echo "Build Complete!"
echo "=========================================="
echo ""
echo "To start all services, run:"
echo "  docker-compose up --build"
echo ""
