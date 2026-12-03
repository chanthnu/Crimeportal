# Crime Portal – Crime Management System

A web-based Crime Portal developed using Java and Spring Boot to manage crime-related records and case information. The application provides a simple interface for adding, viewing, and updating crime records.

## 🚀 Features

- Add new crime records.
- View existing crime records.
- Update case information through the court update page.
- Web-based user interface.
- Backend integration using Spring Boot.
- Database connectivity using MySQL and Spring Data JPA.
- Spring Security dependency for application security.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Backend programming |
| Spring Boot 4.1.1 | Backend framework |
| Spring Data JPA | Database operations |
| Spring Security | Application security |
| MySQL | Database |
| HTML5 | Frontend structure |
| CSS3 | Frontend styling |
| JavaScript | Frontend functionality |
| Maven | Dependency management |

## 📸 Screenshots

Add your actual project screenshots to the `screenshots` folder.

<!-- Replace these placeholders with your actual screenshots -->

| Page | Screenshot |
|---|---|
| Home Page | `screenshots/home.png` |
| Add Crime | `screenshots/add-crime.png` |
| View Crime | `screenshots/view-crime.png` |
| Update Case | `screenshots/update-case.png` |

## ⚙️ Installation and Setup

### Prerequisites

- Java JDK 21
- MySQL Server
- Git
- Internet connection for Maven dependencies

### 1. Clone the repository

```bash
git clone https://github.com/chanthnu/Crimeportal.git
```

### 2. Open the project

```bash
cd Crimeportal
```

Import the project into Eclipse, IntelliJ IDEA, or another Java IDE as a Maven project.

### 3. Create the MySQL database

Open MySQL Workbench and execute:

```sql
CREATE DATABASE crimeportal;
```

### 4. Configure database connection

Update `src/main/resources/application.properties` with your local MySQL configuration.

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/crimeportal
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
```

Set `DB_USERNAME` and `DB_PASSWORD` to your local database credentials. Retain any other required properties from your project configuration.

### 5. Run the application

On Windows:

```bash
mvnw.cmd spring-boot:run
```

Alternatively, run the main Spring Boot application class from your IDE.

### 6. Open in browser

```text
http://localhost:8080
```

## 📂 Project Structure

```text
Crimeportal/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/project/crimeportal/
│   │   │       └── CrimeportalApplication.java
│   │   │
│   │   └── resources/
│   │       ├── static/
│   │       │   ├── index.html
│   │       │   ├── addcrime.html
│   │       │   ├── viewcrime.html
│   │       │   ├── updatecasebycourt.html
│   │       │   ├── crimeportal.js
│   │       │   └── style.css
│   │       │
│   │       └── application.properties
│   │
│   └── test/
│
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

## 🌐 Live Demo

Not deployed yet. The project can currently be run locally.

## 👨‍💻 Developer

**Ganga Chanthnu**

GitHub: [@chanthnu](https://github.com/chanthnu)

---

*This project was developed as a practical Java Spring Boot application to demonstrate backend development, database integration, and frontend development skills.*
