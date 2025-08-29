# BFHL Spring Boot REST API

A Spring Boot REST API implementation for the BFHL challenge that processes arrays and returns categorized data.

## Features

- POST endpoint `/bfhl` that accepts JSON data with an array
- Categorizes input into numbers, alphabets, and special characters
- Calculates sum of numbers and concatenates strings
- Comprehensive error handling and validation
- Dockerized for easy deployment

## API Endpoint

### POST /bfhl

**Request Body:**
```json
{
  "data": ["A", "1", "334", "4", "R", "@"]
}
```

**Response:**
```json
{
  "is_success": true,
  "user_id": "john_doe_17091999",
  "email": "john@xyz.com",
  "roll_number": "ABCD123",
  "odd_numbers": ["1"],
  "even_numbers": ["334", "4"],
  "alphabets": ["A", "R"],
  "special_characters": ["@"],
  "sum": 339,
  "concat_string": "AR"
}
```

## Running Locally

### Prerequisites
- Java 17 or higher
- Maven 3.6+

### Steps
1. Clone the repository
2. Navigate to the project directory
3. Run: `mvn spring-boot:run`
4. The API will be available at `http://localhost:8085`

## Docker Deployment

### Build Docker Image
```bash
docker build -t bfhl-api .
```

### Run with Docker
```bash
docker run -p 8085:8085 bfhl-api
```

### Run with Docker Compose
```bash
docker-compose up -d
```

## Testing the API

### Using curl
```bash
curl -X POST http://localhost:8085/bfhl \
  -H "Content-Type: application/json" \
  -d '{"data": ["A", "1", "334", "4", "R", "@"]}'
```

### Using PowerShell
```powershell
Invoke-RestMethod -Uri "http://localhost:8085/bfhl" -Method POST -ContentType "application/json" -Body '{"data": ["A", "1", "334", "4", "R", "@"]}'
```

## Project Structure

```
src/
├── main/
│   ├── java/com/example/bfhl/
│   │   ├── BfhlApplication.java
│   │   ├── controller/
│   │   │   └── BfhlController.java
│   │   ├── service/
│   │   │   └── BfhlService.java
│   │   ├── model/
│   │   │   ├── DataRequest.java
│   │   │   └── DataResponse.java
│   │   ├── util/
│   │   │   └── AlternateCapsUtil.java
│   │   └── exception/
│   │       └── ApiError.java
│   └── resources/
│       └── application.properties
└── test/
```

## Docker Files

- `Dockerfile`: Multi-stage build configuration
- `docker-compose.yml`: Easy deployment configuration
- `.dockerignore`: Excludes unnecessary files from build context

## Configuration

The application runs on port 8085 by default. You can modify this in `src/main/resources/application.properties`:

```properties
server.port=8085
```