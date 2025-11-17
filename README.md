# Smart Mobility Platform

Enterprise-style microservices system for city mobility management (similar to Uber).

## Architecture

### Microservices
- **Eureka Server** (Port 8761) - Service Discovery
- **User Service** (Port 8081) - User authentication and management
- **Ride Service** (Port 8082) - Ride requests and matching
- **Vehicle Service** (Port 8083) - Vehicle tracking and availability
- **Payment Service** (Port 8084) - Payment processing

## Technology Stack
- **Backend**: Java 17, Spring Boot 3.2.5, Spring Cloud 2023.0.0
- **Service Discovery**: Netflix Eureka
- **Build Tool**: Maven
- **IDE**: IntelliJ IDEA

## Project Structure
```
smart-mobility-platform/
├── eureka-server/          # Service registry
├── user-service/           # User management
├── ride-service/           # Ride operations
├── vehicle-service/        # Vehicle management
├── payment-service/        # Payment processing
└── README.md
```

## Getting Started

### Prerequisites
- Java 17 or higher
- Maven 3.6+
- Docker Desktop (for containerized deployment)
- IntelliJ IDEA (recommended for development)

## Running the Application

### Option 1: Docker Compose (Recommended) 🐳

**Easiest way to run all services together:**

```bash
# 1. Build all services
chmod +x build-all.sh
./build-all.sh

# 2. Start all services with Docker
docker-compose up --build

# 3. Access Eureka Dashboard
open http://localhost:8761
```

See [DOCKER_GUIDE.md](DOCKER_GUIDE.md) for detailed Docker instructions.

### Option 2: Run Locally in IntelliJ

### Setup Instructions

1. **Import Projects in IntelliJ**
   - Open IntelliJ IDEA
   - File → Open → Select `smart-mobility-platform` folder
   - IntelliJ will detect all Maven projects

2. **Reload Maven Projects**
   - Open Maven panel (View → Tool Windows → Maven)
   - Click "Reload All Maven Projects" (🔄 icon)
   - Wait for dependencies to download

3. **Start Services in Order**

   **Step 1: Start Eureka Server**
   ```
   Navigate to: eureka-server/src/main/java/com/smartmobility/eurekaserver/EurekaServerApplication.java
   Right-click → Run 'EurekaServerApplication'
   ```
   - Verify at: http://localhost:8761

   **Step 2: Start Microservices** (in any order)
   - Run `UserServiceApplication` (Port 8081)
   - Run `RideServiceApplication` (Port 8082)
   - Run `VehicleServiceApplication` (Port 8083)
   - Run `PaymentServiceApplication` (Port 8084)

4. **Verify Registration**
   - Open Eureka Dashboard: http://localhost:8761
   - All 4 services should appear under "Instances currently registered with Eureka"

## API Endpoints

### User Service (Port 8081)
- `GET /api/user/health` - Health check
- `GET /api/user/info` - Service information

### Ride Service (Port 8082)
- `GET /api/ride/health` - Health check
- `GET /api/ride/info` - Service information
- `POST /api/ride/request` - Request a new ride
  ```json
  {
    "pickup": "123 Main St",
    "destination": "456 Oak Ave"
  }
  ```
- `GET /api/ride/status/{rideId}` - Get ride status

### Vehicle Service (Port 8083)
- `GET /api/vehicle/health` - Health check
- `GET /api/vehicle/info` - Service information
- `GET /api/vehicle/available?location=downtown` - Get available vehicles
- `GET /api/vehicle/location/{vehicleId}` - Get vehicle location
- `PUT /api/vehicle/{vehicleId}/status` - Update vehicle status
  ```json
  {
    "status": "BUSY"
  }
  ```

### Payment Service (Port 8084)
- `GET /api/payment/health` - Health check
- `GET /api/payment/info` - Service information
- `POST /api/payment/process` - Process payment
  ```json
  {
    "rideId": "RIDE-123",
    "amount": 25.50,
    "paymentMethod": "CREDIT_CARD"
  }
  ```
- `GET /api/payment/status/{transactionId}` - Get payment status
- `POST /api/payment/refund` - Process refund
  ```json
  {
    "transactionId": "TXN-ABC123",
    "amount": 25.50
  }
  ```

## Testing with cURL

### Request a Ride
```bash
curl -X POST http://localhost:8082/api/ride/request \
  -H "Content-Type: application/json" \
  -d '{"pickup": "Downtown", "destination": "Airport"}'
```

### Get Available Vehicles
```bash
curl http://localhost:8083/api/vehicle/available?location=downtown
```

### Process Payment
```bash
curl -X POST http://localhost:8084/api/payment/process \
  -H "Content-Type: application/json" \
  -d '{"rideId": "RIDE-123", "amount": 25.50, "paymentMethod": "CREDIT_CARD"}'
```

## Next Steps

### Phase 2: API Gateway
- [ ] Set up Spring Cloud Gateway
- [ ] Configure routing to microservices
- [ ] Implement load balancing

### Phase 3: Inter-Service Communication
- [ ] Add Feign Client for service-to-service calls
- [ ] Implement circuit breakers with Resilience4j

### Phase 4: Event-Driven Architecture
- [ ] Integrate Apache Kafka
- [ ] Implement event publishing/subscribing
- [ ] Add event-driven workflows

### Phase 5: Database Integration
- [ ] Set up PostgreSQL
- [ ] Add Spring Data JPA
- [ ] Implement database per service pattern

### Phase 6: Security
- [ ] Implement JWT authentication
- [ ] Add Spring Security
- [ ] Secure inter-service communication

### Phase 7: Containerization
- [ ] Create Dockerfiles for each service
- [ ] Set up docker-compose.yml
- [ ] Build and test containers

### Phase 8: Kubernetes Deployment
- [ ] Create Kubernetes manifests
- [ ] Deploy to Minikube/k3s
- [ ] Set up service mesh (optional)

### Phase 9: Frontend
- [ ] Build Angular customer dashboard
- [ ] Build Angular admin dashboard
- [ ] Integrate with backend APIs

### Phase 10: Observability
- [ ] Add distributed tracing (Zipkin/Jaeger)
- [ ] Implement centralized logging (ELK Stack)
- [ ] Set up monitoring (Prometheus + Grafana)

## Troubleshooting

### Services not registering with Eureka
- Ensure Eureka Server is running first
- Check `application.yml` for correct Eureka URL
- Verify no port conflicts

### Port already in use
- Check if another service is using the port
- Stop the conflicting process or change the port in `application.yml`

### Maven dependencies not resolving
- Reload Maven projects
- File → Invalidate Caches → Invalidate and Restart
- Check internet connection

## Contributing
This is a portfolio/learning project demonstrating enterprise microservices architecture.

## License
MIT License
