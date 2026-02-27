# Spring Boot Sample Calculation Web API

A specialized Web API built with Spring Boot to handle mathematical operations. This project demonstrates clean RESTful architecture and Java-based backend development.


### Prerequisites
* **Java 17** or higher
* **Maven 3.6+** (or use the included `./mvnw`)

### Installation
1. **Clone the repository**
   ```bash
   git clone [https://github.com/abhilashplabs/springboot-sample-calculatio-web-api.git](https://github.com/abhilashplabs/springboot-sample-calculatio-web-api.git)
2. Navigate to project directory

Bash
cd springboot-sample-calculatio-web-api

3. Build and Run

Bash
./mvnw spring-boot:run

**Features & Endpoints**
Method	Endpoint	Description
GET	/api/add	Adds two numbers (params: a, b)
GET	/api/subtract	Subtracts two numbers (params: a, b)
GET	/api/multiply	Multiplies two numbers (params: a, b)
GET	/api/divide	Divides two numbers (params: a, b)

**Example Request**
GET http://localhost:8080/api/add?a=10&b=20

**Project Structure**
src/main/java - Contains the Java source code (Controllers, Services).

src/main/resources - Configuration files like application.properties.

src/test - Unit and integration tests.


**Running Tests**
To ensure the calculation logic is working correctly, run:

Bash
./mvnw test
