# Distributed Logs System

A high-performance, distributed log management system designed for efficient log ingestion, storage, and querying.

## 📋 Overview

This project provides a distributed system for handling log data with the following key features:
- **Scalable Log Ingestion**: Efficiently ingest logs from multiple sources
- **Distributed Storage**: Store logs across multiple nodes for fault tolerance
- **Fast Querying**: Quickly search and retrieve logs based on various criteria
- **High Availability**: Built with redundancy to ensure system reliability

## 🏗️ Architecture

The system is built using a microservices architecture with the following components:

### Core Components
- **Log Ingestion Service**: Handles receiving and processing log entries
- **Log Query Service**: Manages log search and retrieval operations
- **Storage Layer**: Distributed storage for log persistence
- **API Gateway**: Single entry point for all client interactions

### Data Flow
1. Logs are ingested through the Log Ingestion Service
2. Data is processed and stored in the distributed storage
3. Queries are handled by the Log Query Service
4. Results are aggregated and returned to the client

## 🚀 Getting Started

### Prerequisites
- Java 17 or higher
- Maven 3.6.3 or higher
- Docker (for containerized deployment)
- PostgreSQL (for metadata storage)

### Installation

1. Clone the repository:
   ```bash
   git clone https://github.com/yourusername/DistributedLogs.git
   cd DistributedLogs
   ```

2. Build the project:
   ```bash
   mvn clean install
   ```

3. Configure the application:
   - Copy `src/main/resources/application.properties.template` to `application.properties`
   - Update the configuration with your database credentials and other settings

4. Run the application:
   ```bash
   mvn spring-boot:run
   ```

## 🛠️ API Endpoints

### Log Ingestion
- `POST /api/v1/logs` - Ingest a new log entry
  ```json
  {
    "level": "INFO",
    "message": "Application started",
    "resourceId": "server-1234",
    "timestamp": "2024-01-22T18:30:45Z",
    "traceId": "abc-xyz-123",
    "spanId": "span-456",
    "commit": "5e5342f",
    "metadata": {
      "parentResourceId": "server-0987"
    }
  }
  ```

### Log Querying
- `GET /api/v1/logs` - Search logs with filters
  - Query Parameters:
    - `level`: Filter by log level (INFO, ERROR, WARN, etc.)
    - `resourceId`: Filter by resource ID
    - `startTime`: Start time for the query range (ISO-8601 format)
    - `endTime`: End time for the query range (ISO-8601 format)
    - `message`: Full-text search in log messages

## 📊 Data Model

### LogEntry
```java
public class LogEntry {
    private String id;
    private String level;
    private String message;
    private String resourceId;
    private Instant timestamp;
    private String traceId;
    private String spanId;
    private String commit;
    private Map<String, String> metadata;
    // Getters and setters
}
```
