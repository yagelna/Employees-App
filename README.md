# Employees App

Simple web app to manage employees: view all, add new, update existing and serach by email.

---

## How to Run

### Backend (Spring Boot)
1. Requirements: **Java 17+**, **Maven [optional- Maven Wrapper (mvnw.cmd) included]**, **MySQL**.
2. Create DB (e.g. `employees_db`) and update `application.properties` with credentials.
3. Run:
   ```bash
   .\mvnw.cmd spring-boot:run # or mvn spring-boot:run
   ```
4. Access the API at `http://localhost:8080/`

### Frontend (React)
1. Requirements: **Node.js (16+)**, **npm**.
2. Navigate to the `frontend` directory.
3. Install dependencies:
   ```bash
   npm install
   ```
4. Run the app:
   ```bash
   npm run dev
   ```
5. Access the app at `http://localhost:5173/` (or your configured port)

## API Endpoints
- **GET** `/api/employees` - Get all employees
- **POST** `/api/employees` - Create a new employee
- **PUT** `/api/employees/{id}` - Update an existing employee
- **GET** `/api/employees?email={email}` - Find employee by email

### Example Request (POST / PUT)

```http
POST /api/employees
Content-Type: application/json

{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@example.com",
}
```

### Example Response (GET)

```http
GET /api/employees?email=john.doe@example.com
```

```json
{
  "id": 1,
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@example.com"
}
```