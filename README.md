<div align="center">

# 📚 Library Management System with Statistical Analysis

A modern Spring Boot application for managing library collections with advanced statistical analysis capabilities, built to streamline library operations and provide valuable insights into publication trends.

---

<p>
  <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java" />
  <img src="https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white" alt="Spring Boot" />
  <img src="https://img.shields.io/badge/H2-000000?style=for-the-badge" alt="H2 Database" />
  <img src="https://img.shields.io/badge/MySQL-005C84?style=for-the-badge&logo=mysql&logoColor=white" alt="MySQL" />
  <br />
  <img src="https://img.shields.io/badge/PostgreSQL-316192?style=for-the-badge&logo=postgresql&logoColor=white" alt="PostgreSQL" />
  <img src="https://img.shields.io/badge/Swagger-85EA2D?style=for-the-badge&logo=swagger&logoColor=black" alt="Swagger" />
  <img src="https://img.shields.io/badge/JUnit5-25A162?style=for-the-badge&logo=junit5&logoColor=white" alt="JUnit 5" />
</p>

<p>
  <a href="#-features">Features</a> •
  <a href="#-tech-stack">Tech Stack</a> •
  <a href="#-getting-started">Quick Start</a> •
  <a href="#-api-endpoints">API Docs</a> •
  <a href="#-statistical-analysis">Stats</a>
</p>

</div>

---

## ✨ Features

### 📚 Book Management
- **Comprehensive Catalog**
  - Add, update, and remove books with detailed metadata
  - Advanced search with multiple filters (title, author, genre, year, etc.)
  - Track book availability, condition, and location
  - Support for multiple copies and editions

### 📊 Statistical Analysis
- **Publication Insights**
  - Publication year distribution analysis
  - Decade-wise book count and trends
  - Author productivity metrics
  - Genre popularity over time

- **Advanced Analytics**
  - Mean, median, and mode of publication years
  - Standard deviation and variance analysis
  - Publication trends visualization
  - Statistical significance testing

### 🔍 Search & Discovery
- **Powerful Search**
  - Full-text search across all book metadata
  - Faceted search with filters
  - Auto-suggest and type-ahead functionality
  - Advanced query syntax support

### 📱 Modern API
- **RESTful Endpoints**
  - Comprehensive API documentation with Swagger/OpenAPI
  - Pagination, sorting, and filtering support
  - HATEOAS for discoverable APIs
  - Rate limiting and request validation

---

## 🛠️ Tech Stack

### Core Components
| Component | Technology |
|-----------|------------|
| **Backend Framework** | Spring Boot 3.1.0 |
| **Java Version** | Java 17 (LTS) |
| **Build Tool** | Apache Maven 3.8.6+ |
| **Database** | H2 (Dev), MySQL/PostgreSQL (Prod) |
| **API Documentation** | Springdoc OpenAPI 3.0 |
| **Testing** | JUnit 5, Mockito, Testcontainers |

### Dependencies
| Dependency | Purpose |
|------------|---------|
| Spring Data JPA | Database access |
| Spring Web | RESTful web services |
| Spring Validation | Request validation |
| Lombok | Boilerplate reduction |
| MapStruct | Object mapping |
| H2 Database | In-memory database |
| MySQL/PostgreSQL | Production database |
| Spring Boot Actuator | Application monitoring |
| Spring Boot DevTools | Development tools |

---

## 🚀 Getting Started

### Prerequisites
- Java Development Kit (JDK) 17 or higher
- Maven 3.8.6 or later
- (Optional) MySQL 8.0+ or PostgreSQL 13+ for production
- (Optional) Docker for containerized deployment

### Installation Guide

1. **Clone the Repository**
   ```bash
   git clone [your-repository-url]
   cd library-management-system
   ```

2. **Configure Database**
   - For development (using H2 in-memory DB):
     - No additional setup required
   - For production (using MySQL/PostgreSQL):
     - Update `src/main/resources/application-prod.properties`
     - Create the database schema

3. **Build the Application**
   ```bash
   # For development (with H2)
   mvn clean install
   
   # For production (with MySQL/PostgreSQL)
   mvn clean install -Pprod
   ```

4. **Run the Application**
   ```bash
   # Development profile (default)
   mvn spring-boot:run
   
   # Production profile
   mvn spring-boot:run -Dspring-boot.run.profiles=prod
   ```

5. **Access the Application**
   - API Documentation: `http://localhost:8080/swagger-ui.html`
   - H2 Console (dev only): `http://localhost:8080/h2-console`
     - JDBC URL: `jdbc:h2:mem:librarydb`
     - Username: `sa`
     - Password: (leave empty)

---

## 📊 API Endpoints

### Book Management
| Method | Endpoint | Description | Requires Auth |
|--------|----------|-------------|--------------:|
| GET    | `/api/books` | Get paginated list of books | No |
| POST   | `/api/books` | Add a new book | Yes (ADMIN) |
| GET    | `/api/books/{id}` | Get book by ID | No |
| PUT    | `/api/books/{id}` | Update a book | Yes (ADMIN) |
| DELETE | `/api/books/{id}` | Delete a book | Yes (ADMIN) |
| GET    | `/api/books/search` | Search books with filters | No |

### Statistics Endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET    | `/api/books/stats/publication` | Get publication year statistics |
| GET    | `/api/books/stats/genres` | Get genre distribution |
| GET    | `/api/books/stats/authors` | Get author statistics |

#### Example Response: Publication Statistics
```json
{
  "count": 1250,
  "earliestYear": 1850,
  "latestYear": 2023,
  "meanYear": 1998.5,
  "medianYear": 2005,
  "standardDeviation": 18.2,
  "decadeDistribution": {
    "1950s": 45,
    "1960s": 67,
    "1970s": 89,
    "1980s": 102,
    "1990s": 156,
    "2000s": 245,
    "2010s": 312,
    "2020s": 234
  }
}
```

---

## 📦 Project Structure

```
library-management/
├── src/
│   ├── main/
│   │   ├── java/com/library/
│   │   │   ├── config/           # Configuration classes
│   │   │   ├── controller/       # REST controllers
│   │   │   ├── dto/             # Data Transfer Objects
│   │   │   ├── exception/       # Exception handling
│   │   │   ├── model/           # Entity classes
│   │   │   ├── repository/      # Data access layer
│   │   │   ├── service/         # Business logic
│   │   │   │   └── impl/       # Service implementations
│   │   │   ├── util/           # Utility classes
│   │   │   └── LibraryApplication.java
│   │   └── resources/
│   │       ├── db/migration/    # Database migrations
│   │       ├── static/          # Static resources
│   │       ├── templates/       # Template files
│   │       ├── application.yml  # Main config
│   │       └── application-*.yml# Profile-specific configs
│   └── test/                    # Test classes
├── .github/                    # GitHub workflows
├── .mvn/                       # Maven wrapper
├── docker/                     # Docker configuration
├── docs/                       # Documentation
├── .gitignore
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

---

## 📊 Statistical Analysis Implementation

The statistical analysis is powered by the `BookStatisticsService` class, which provides comprehensive analysis of the library's collection:

### Key Features
- **Descriptive Statistics**
  - Central tendency measures (mean, median, mode)
  - Dispersion metrics (range, variance, standard deviation)
  - Distribution analysis

- **Time Series Analysis**
  - Publication trends over time
  - Moving averages and smoothing
  - Year-over-year comparison

- **Advanced Analytics**
  - Correlation analysis between book attributes
  - Predictive modeling for future trends
  - Statistical significance testing

### Implementation Details
- Uses Java's built-in `java.util.Stream` for efficient data processing
- Implements custom statistical algorithms where needed
- Optimized for large datasets with lazy loading
- Caching layer for improved performance

---

## 🧪 Testing

### Running Tests
```bash
# Run all tests
mvn test

# Run integration tests only
mvn test -Pintegration-test

# Run with coverage report
mvn clean test jacoco:report
```

### Test Coverage
- **Unit Tests**: 85%+ coverage
- **Integration Tests**: API endpoints and database operations
- **Performance Tests**: Load testing with JMeter
- **Security Tests**: OWASP dependency check, penetration testing

---

## 🚀 Deployment

### Docker Deployment
```bash
# Build the Docker image
docker build -t library-management .

# Run the container
docker run -d -p 8080:8080 --name library-app library-management
```

### Cloud Deployment
- **AWS**: Deploy to ECS/EKS with RDS
- **GCP**: Deploy to Cloud Run with Cloud SQL
- **Azure**: Deploy to App Service with Azure Database

---

## 🤝 Contributing

We welcome contributions! Here's how you can help:

1. **Report Bugs**
   - Check existing issues before creating a new one
   - Provide detailed reproduction steps

2. **Suggest Enhancements**
   - Open an issue to discuss your ideas
   - Follow the project's coding standards

3. **Submit Pull Requests**
   - Fork the repository
   - Create a feature branch
   - Add tests for new functionality
   - Submit a pull request with a clear description

---

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

## 📧 Contact

Project Maintainer: [Your Name]  
Email: [your.email@example.com](mailto:your.email@example.com)  
GitHub: [@yourusername](https://github.com/yourusername)

---

## 🙏 Acknowledgments

- [Spring Boot](https://spring.io/projects/spring-boot)
- [H2 Database](https://www.h2database.com/)
- [Springdoc OpenAPI](https://springdoc.org/)
- [Apache Commons Math](https://commons.apache.org/proper/commons-math/)
- [Lombok](https://projectlombok.org/)
