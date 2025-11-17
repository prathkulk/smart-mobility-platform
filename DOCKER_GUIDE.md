# Docker Deployment Guide

This guide explains how to run all microservices using Docker Compose.

## Prerequisites

1. **Docker Desktop** installed and running
   - Download from: https://www.docker.com/products/docker-desktop
   - Verify: `docker --version` and `docker-compose --version`

2. **Maven** installed (for building JARs)
   - Verify: `mvn --version`

## Quick Start (3 Commands)

```bash
# 1. Build all services
./build-all.sh

# 2. Start all services with Docker Compose
docker-compose up --build

# 3. To stop all services
docker-compose down
```

## Detailed Instructions

### Step 1: Make Build Script Executable

```bash
chmod +x build-all.sh
```

### Step 2: Build All Services

This creates JAR files for each service:

```bash
./build-all.sh
```

This will:
- Clean previous builds
- Package each service as a JAR file
- Skip tests for faster builds
- Place JARs in each service's `target/` directory

**Expected output:**
```
Building Eureka Server...
[INFO] BUILD SUCCESS
Building User Service...
[INFO] BUILD SUCCESS
...
```

### Step 3: Build and Start Docker Containers

```bash
docker-compose up --build
```

This will:
1. Build Docker images for each service
2. Create a Docker network (`smart-mobility-network`)
3. Start Eureka Server first (with health check)
4. Wait for Eureka to be healthy
5. Start all other services in parallel
6. Connect all services to the same network

**Expected output:**
```
Creating network "smart-mobility-platform_smart-mobility-network" with driver "bridge"
Building eureka-server
...
Creating eureka-server ... done
Creating user-service ... done
Creating ride-service ... done
Creating vehicle-service ... done
Creating payment-service ... done
```

### Step 4: Verify Services are Running

**Check Docker containers:**
```bash
docker ps
```

You should see 5 containers running:
- eureka-server (port 8761)
- user-service (port 8081)
- ride-service (port 8082)
- vehicle-service (port 8083)
- payment-service (port 8084)

**Check Eureka Dashboard:**
```
http://localhost:8761
```

All 4 microservices should be registered.

**Test Service Endpoints:**
```bash
# User Service
curl http://localhost:8081/api/user/health

# Ride Service
curl http://localhost:8082/api/ride/health

# Vehicle Service
curl http://localhost:8083/api/vehicle/health

# Payment Service
curl http://localhost:8084/api/payment/health
```

## Docker Compose Commands

### Start services (detached mode - runs in background)
```bash
docker-compose up -d
```

### View logs
```bash
# All services
docker-compose logs -f

# Specific service
docker-compose logs -f user-service
```

### Stop services
```bash
docker-compose stop
```

### Stop and remove containers
```bash
docker-compose down
```

### Rebuild specific service
```bash
docker-compose up --build user-service
```

### Restart a service
```bash
docker-compose restart ride-service
```

### Scale a service (run multiple instances)
```bash
docker-compose up --scale user-service=3
```

## Troubleshooting

### Issue: "Cannot connect to Docker daemon"
**Solution:** Start Docker Desktop

### Issue: Port already in use
**Solution:** 
```bash
# Stop all containers
docker-compose down

# Or find and kill process using the port
lsof -ti:8761 | xargs kill -9
```

### Issue: Services not registering with Eureka
**Solution:**
1. Check Eureka Server logs: `docker-compose logs eureka-server`
2. Wait 30-60 seconds for registration
3. Verify network: `docker network inspect smart-mobility-platform_smart-mobility-network`

### Issue: Build fails
**Solution:**
```bash
# Clean everything and rebuild
mvn clean
./build-all.sh
docker-compose down
docker-compose up --build
```

### Issue: Out of disk space
**Solution:**
```bash
# Remove unused Docker images and containers
docker system prune -a
```

## Development Workflow

### Making Code Changes

1. **Stop the service:**
   ```bash
   docker-compose stop user-service
   ```

2. **Make your code changes**

3. **Rebuild the service:**
   ```bash
   cd user-service
   mvn clean package -DskipTests
   cd ..
   ```

4. **Restart with new build:**
   ```bash
   docker-compose up --build user-service
   ```

### Viewing Logs in Real-time

```bash
# All services
docker-compose logs -f

# Multiple specific services
docker-compose logs -f user-service ride-service
```

## Architecture Overview

```
┌─────────────────────────────────────────────────────────┐
│                  Docker Network                          │
│              smart-mobility-network                      │
│                                                          │
│  ┌──────────────┐                                       │
│  │ Eureka Server│ :8761                                 │
│  └──────┬───────┘                                       │
│         │                                                │
│    ┌────┴────┬──────────┬──────────┐                   │
│    │         │          │          │                    │
│  ┌─▼──┐   ┌─▼──┐    ┌─▼──┐    ┌─▼──┐                 │
│  │User│   │Ride│    │Veh │    │Pay │                  │
│  │:8081   │:8082    │:8083    │:8084                   │
│  └────┘   └────┘    └────┘    └────┘                   │
│                                                          │
└─────────────────────────────────────────────────────────┘
         │         │         │         │
         └─────────┴─────────┴─────────┘
              Exposed to host
```

## Next Steps

- Add PostgreSQL database containers
- Add Kafka/RabbitMQ for messaging
- Add API Gateway container
- Add monitoring (Prometheus + Grafana)
- Deploy to Kubernetes

## Useful Commands Reference

```bash
# Build all JARs
./build-all.sh

# Start all services
docker-compose up

# Start in background
docker-compose up -d

# Stop all services
docker-compose down

# View logs
docker-compose logs -f

# Rebuild and start
docker-compose up --build

# Remove all containers and volumes
docker-compose down -v

# Check running containers
docker ps

# Execute command in container
docker exec -it user-service sh
```
