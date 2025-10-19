# Computer Store Management System

A desktop application built in **Java Swing** for managing sales, clients, inventory, and reports in a computer store.  
It connects to a **MySQL** database and provides basic CRUD operations for day-to-day management.  
The user interface is intentionally simple and focused on functionality.

---

## Features

- Sales Management: create and view sales records.  
- Client Management: add, edit, and manage client information.  
- Inventory Control: manage desktop and laptop equipment.  
- Reports: generate summaries and date-based sales reports.  
- Asynchronous table updates using `SwingWorker` for smoother UI responsiveness.

---

## Technologies Used

| Component | Technology |
|------------|-------------|
| Language | Java 17 or higher |
| IDE | NetBeans |
| GUI | Java Swing |
| Database | MySQL |
| Data Access | JDBC | MySQL Connector/J 9.4.0 (JDBC driver for MySQL)
| Build Tool | Maven or NetBeans project configuration |

---

## Setup Instructions

### 1. Clone the Repository

git clone https://github.com/YOUR_USERNAME/computer-store.git
cd computer-store

### 2. Set Up the Database

A script is provided at:

/database/computec_db.sql

Sample data is provided at:

/database/sample_data.sql

### 3. Configure Database Connection

you will find an example configuration file at:

src/main/resources/db.properties.example

Then edit it with your own database credentials and place it in src/main/resources/.

### 4. Run the Application

If using NetBeans:

    1. Open the project in NetBeans.

    2. Clean and Build the project.

    3. Run the main class StoreApp.

If using Maven from the command line:

    mvn clean compile exec:java

### 5. Project Structure

```plaintext
computer-store/
├── src/
│   ├── main/
│   │   ├── java/com/computec/computerstore/
│   │   │   ├── controller/   # Logic and database access
│   │   │   ├── dao/          # Data access objects
│   │   │   ├── database/     # Database connection 
│   │   │   ├── dto/          # Data transfer objects
│   │   │   ├── manager/      # Manager class
│   │   │   ├── model/        # Data models
│   │   │   ├── service/      # Service files
│   │   │   ├── util/         # Util files
│   │   │   ├── view/         # Swing UI panels
│   │   │   └── ComputerStore.java     # Application entry point
│   │   └── resources/
│   │       └── db.properties.example
│   │  
│   └── test/
│       └── ...               # Unit tests 
│
├── database/
│   └── computec_db.sql       # Database schema and sample data
│
├── README.md
└── .gitignore
```

###  Author

Miguel Garrido Venegas
Talca, Maule Region, Chile

###  License and Usage

This project was developed for educational and portfolio purposes.
It demonstrates practical use of Java Swing for a desktop interface, MySQL for relational data management.