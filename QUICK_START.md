# Quick Start Guide - Smart Mobility Platform

## 🚀 Run All Services with One Command

### Prerequisites Check
```bash
# Check Docker
docker --version
docker-compose --version

# Check Maven
mvn --version

# Check Java
java -version  # Should be 17+
```

### 3-Step Deployment

```bash
# Step 1: Navigate to project directory
cd /Users/prathameshkulkarni/smart-mobility-platform

# Step 2: Build all services
chmod +x build-all.sh
./build-all.sh

# Step 3: Start everything with Docker
docker-compose up --build
```

### ✅ Verify Everything is Running

**1. Check Eureka Dashboard**
```
http://localhost:8761
```
You should see 4 services registered:
- USER-SERVICE
- RIDE-SERVICE  
- VEHICLE-SERVICE
- PAYMENT-SERVICE

**2. Test Service Endpoints**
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

**3. Check Docker Containers**
```bash
docker ps
```
Should show 5 running containers.

## 🛑 Stop All Services

```bash
docker-compose down
```

## 📊 View Logs

```bash
# All services
docker-compose logs -f

# Specific service
docker-compose logs -f user-service
```

## 🔄 Restart After Code Changes

```bash
# 1. Stop services
docker-compose down

# 2. Rebuild specific service
cd user-service
mvn clean package -DskipTests
cd ..

# 3. Restart
docker-compose up --build user-service
```

## 📚 More Information

- **Detailed Docker Guide**: [DOCKER_GUIDE.md](DOCKER_GUIDE.md)
- **Full Documentation**: [README.md](README.md)
- **API Documentation**: See README.md for all endpoints

## 🎯 What's Running?

| Service | Port | URL | Purpose |
|---------|------|-----|---------|
| Eureka Server | 8761 | http://localhost:8761 | Service Discovery |
| User Service | 8081 | http://localhost:8081 | User Management |
| Ride Service | 8082 | http://localhost:8082 | Ride Operations |
| Vehicle Service | 8083 | http://localhost:8083 | Vehicle Tracking |
| Payment Service | 8084 | http://localhost:8084 | Payment Processing |

## 🐛 Common Issues

**Port already in use?**
```bash
docker-compose down
# Or kill specific port
lsof -ti:8761 | xargs kill -9
```

**Services not registering?**
- Wait 30-60 seconds for registration
- Check logs: `docker-compose logs eureka-server`

**Build failed?**
```bash
mvn clean
./build-all.sh
```

## 🎉 Success!

If all services are showing in Eureka dashboard and health checks pass, you're ready to go!

Next steps:
- Add API Gateway
- Integrate PostgreSQL
- Add Kafka for messaging
- Build Angular frontend
