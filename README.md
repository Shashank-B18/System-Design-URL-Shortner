# 🔗 System Design: URL Shortener

A highly scalable, containerized URL Shortener service built with Java. This project demonstrates core system design principles for building a URL shortening service (like Bitly or TinyURL), featuring a modular architecture, environment-based database configuration, and optimized Docker deployments.

## 🚀 Features

* **URL Shortening & Redirection:** Fast and efficient conversion of long URLs to short aliases, and reliable redirection back to the original links.
* **Modular Architecture:** Clean separation of concerns using the MVC pattern (Data Access Object, Servlet Controllers, Utilities).
* **System Design Focused:** Built with scalability, high availability, and low latency in mind.
* **Environment-Based DB Configuration:** Seamlessly inject database credentials and URIs via environment variables for secure and flexible deployments.
* **Multi-Stage Docker Build:** Optimized, lightweight, and secure containerization using a multi-stage Dockerfile.

## 🛠️ Tech Stack

* **Backend:** Java, Java Servlets
* **Build Tool:** Maven (`pom.xml`)
* **Database:** Relational/NoSQL Database (Configured via env vars)
* **Containerization:** Docker (Multi-stage build)

## 📂 Project Structure

```text
SystemDesignProject/
└── URLShortener/
    ├── src/main/
    │   ├── java/com/example/urlshortener/
    │   │   ├── dao/         # Data Access Objects for database interactions
    │   │   ├── servlet/     # HTTP request handlers and API endpoints
    │   │   └── util/        # Core business logic, Base62 encoding, and hashing
    │   ├── resources/       # Environment configs and application properties
    │   └── webapp/          # Web application resources and WEB-INF directory
    ├── target/              # Compiled binaries and packaged build artifacts
    ├── .gitignore           # Version control exclusion rules
    ├── Dockerfile           # Multi-stage containerization instructions
    └── pom.xml              # Maven project dependencies and build configuration
```

## ⚙️ Core Components

* **`servlet/`:** Acts as the entry point for incoming HTTP requests. It handles the mapping for generating short URLs (`POST`) and redirecting to the original long URLs (`GET`).
* **`dao/`:** Isolates the persistence layer. Contains the logic to perform CRUD operations on the database (e.g., saving a new URL mapping, retrieving an original URL by its shortened hash).
* **`util/`:** Houses the algorithms responsible for generating unique, collision-resistant short aliases (typically using Base62 encoding and hashing mechanisms).
* **`Dockerfile`:** Implements a multi-stage build process to keep the final container image lightweight. It handles environment-based database configurations seamlessly, ensuring smooth transitions between Dev, Test, and Prod environments.

## 🏗️ System Design Highlights

This project addresses standard URL shortener system design challenges:

* **Unique ID Generation:** Efficient generation of short keys ensuring low latency and collision resistance.
* **Database Agnosticism:** The DAO pattern ensures the underlying database can be swapped or scaled with minimal impact on the core application logic.
* **High Read/Write Ratio:** Optimized for a read-heavy system where redirections occur much more frequently than link creation.
* **Scalability:** Stateless application design allowing for easy horizontal scaling via load balancers.

## 🐳 Running with Docker (Recommended)

This project uses a multi-stage Dockerfile to keep the final image small and secure.

**Build the Docker Image:**
```bash
docker build -t url-shortener .
```

**Run the Container:**
Pass your database credentials and configurations via environment variables when running the container.
```bash
docker run -p 8080:8080 \
  -e DB_URL=jdbc:mysql://your-db-host:3306/urldb \
  -e DB_USERNAME=your_user \
  -e DB_PASSWORD=your_password \
  url-shortener
```

## 💻 Local Development Setup

**Prerequisites**
* Java 17 or higher
* Maven 3.6+
* Tomcat (or similar Servlet container)
* Docker (optional, for db setup)

**Installation**

1. **Clone the repository:**
   ```bash
   git clone [https://github.com/Shashank-B18/SystemDesignProject.git](https://github.com/Shashank-B18/SystemDesignProject.git)
   cd SystemDesignProject/URLShortener
   ```

2. **Build the application:**
   ```bash
   mvn clean install
   ```

3. **Deploy:**
   Deploy the generated `.war` file from the `target/` directory to your local Tomcat server or run it using your preferred IDE's server integration.

## 📝 License

This project is open-source and available under the MIT License.
