## Metro Ticket Booking System (Task 1)

Full-stack metro ticket booking system using **Spring Boot** (backend) and **React + Vite** (frontend).

Users can buy a ticket between two stations. The generated **ticket ID** acts as the ticket and can be used:

- At most **twice**: once for **entry**, once for **exit**
- Only **within 18 hours** of purchase
- **Exit is only allowed after entry** has been validated

---

### Assumptions

- **No authentication** / login (as required in the task).
- Stations and prices are defined in `backend/src/main/resources/stations.json`:
  - Fare is calculated as `|price(destination) - price(source)|`.
  - There are **20 stations**, named `A` to `T`.
- Every station is reachable from every other station.
- Time-based logic (18 hours, expiry) uses the **server clock**.
- Ticket ID is a **16-character uppercase string** derived from a UUID.
- Database is **PostgreSQL** running locally.
- Backend and frontend run on the same machine:
  - Backend: `http://localhost:8080`
  - Frontend: `http://localhost:5173`

---

### Tech Stack

- **Backend**: Java 17, Spring Boot, Spring Web, Spring Data JPA, PostgreSQL, Jackson
- **Frontend**: React (Vite)
- **Database**: PostgreSQL (`metrodb`)

---

### 1. Backend Setup

#### 1.1. Prerequisites

- Java 17+
- PostgreSQL installed and running
- PowerShell

Create database (example):

```sql
CREATE DATABASE metrodb;
```

#### 1.2. Configure environment variables (`.env`)

In `backend/` create a `.env` file:

```properties
DB_URL=jdbc:postgresql://localhost:5432/metrodb
DB_USERNAME=postgres
DB_PASSWORD=your_password_here
```

`.env` is **git-ignored** and values are loaded into the environment before starting the app.

Ensure `backend/src/main/resources/application.properties` uses these:

```properties
spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

server.port=8080
```

#### 1.3. Run backend

From the `backend/` folder in PowerShell:

```powershell
cd backend
Get-Content .env | ForEach-Object {
  if ($_ -match '^(.*?)=(.*)$') {
    [Environment]::SetEnvironmentVariable($matches[1], $matches[2])
  }
}

.\mvnw.cmd spring-boot:run
```

The backend will start on `http://localhost:8080`.

---

### 2. Frontend Setup

#### 2.1. Prerequisites

- Node.js (v18+ recommended)

#### 2.2. Install and run

From the project root:

```powershell
cd frontend
npm install
npm run dev
```

The frontend will be available at `http://localhost:5173`.

---

### 3. How to Use the Application

1. Start **backend** (Step 1.3).
2. Start **frontend** (Step 2.2) and open `http://localhost:5173` in a browser.
3. In the **Buy Ticket** section:
   - Select **Source** and **Destination** stations.
   - Click **Buy** to create a ticket.
   - The response shows ticket ID, fare, status, and expiry time.
4. In the **Use Ticket** section:
   - The ticket ID is pre-filled (or you can paste one).
   - Click **Validate Entry** to simulate entering the station.
   - Click **Validate Exit** to simulate exiting the station.
5. You will see **success or error messages** and full ticket details (status, timestamps).

---

### 4. Business Rules (Summary)

- Fare between stations X and Y is `|price(Y) - price(X)|` from `stations.json`.
- Ticket can be used **only twice**:
  - First for **entry** (status becomes `ENTERED`).
  - Then for **exit** (status becomes `COMPLETED`).
- **Exit is rejected** if entry was never used.
- After **18 hours** from creation, ticket becomes `EXPIRED` and cannot be used.
- Any extra attempts after completion or expiry return a clear error message from the backend.
