# Courier Service Website

Industry-level courier service website with Next.js frontend and Spring Boot backend.

## Features

- **Quote Calculator**: Real-time shipping cost estimation
- **Package Tracking**: Track shipments with detailed history
- **Booking System**: Multi-step delivery request form
- **User Dashboard**: Manage shipments and view history
- **Premium UI**: Modern, responsive design with glassmorphism effects

## Tech Stack

### Frontend
- Next.js 16
- React
- Vanilla CSS with CSS Variables
- Lucide React Icons

### Backend
- Spring Boot 2.7.18
- Spring Data JPA
- MySQL Database
- Lombok

## Setup Instructions

### Prerequisites
- Java 11
- Node.js 18+
- MySQL Server
- Maven

### Database Setup
1. Install MySQL
2. Create database (auto-created on first run):
   ```sql
   CREATE DATABASE courier_db;
   ```
3. Update credentials in `backend/src/main/resources/application.properties` if needed

### Backend Setup
```bash
cd backend
mvn clean package
java -jar target/backend-0.0.1-SNAPSHOT.jar
```
Backend runs on: `http://localhost:8080`

### Frontend Setup
```bash
cd frontend
npm install
npm run dev
```
Frontend runs on: `http://localhost:3000`

## API Endpoints

- `POST /api/quote/calculate` - Calculate shipping quote
- `GET /api/tracking/{id}` - Get tracking status

## Project Structure

```
curiar-project/
├── backend/                 # Spring Boot Backend
│   ├── src/
│   │   └── main/
│   │       └── java/com/courier/
│   │           ├── controller/    # REST Controllers
│   │           ├── service/       # Business Logic
│   │           ├── model/         # JPA Entities
│   │           └── repository/    # Data Access
│   └── pom.xml
├── frontend/                # Next.js Frontend
│   ├── src/
│   │   ├── app/            # Pages
│   │   └── components/     # React Components
│   └── package.json
└── README.md
```

## Features Overview

### Pages
- Home - Hero section with company overview
- Quote - Instant shipping quote calculator
- Tracking - Real-time package tracking
- Booking - Multi-step delivery request form
- Services - Service offerings
- Contact - Contact form and information
- News - Blog and company updates
- Dashboard - User account management

## License

MIT
