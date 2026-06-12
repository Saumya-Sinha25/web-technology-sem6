# CareFlow - Hospital Management Portal

A modernized, responsive Java Web application for Hospital management developed using **Java Servlets**, **Tomcat 9**, **MySQL**, and **Maven**.

The application features a dark glassmorphic single-page dashboard shell, real-time metrics APIs, active registry directories for doctors and patients, pharmacy medicine inventory tracking, and transaction billing discharge history.

---

## System Requirements

To run this project from scratch, ensure you have the following installed on your machine:
1. **Java Development Kit (JDK)**: JDK 8, 11, 17, or 21+
2. **Apache Maven**: Version 3.6+
3. **MySQL Server**: Version 8.0+
4. **Apache Tomcat**: Version 9.x (supporting `javax.servlet` API namespace)

---

## How to Run from Scratch

Follow these step-by-step terminal instructions from the root directory of the project:

### Step 1: Start System Services
Make sure your MySQL and Tomcat servers are running. On macOS with Homebrew, run:
```bash
brew services start mysql
brew services start tomcat@9
```

### Step 2: Initialize Database Schema
Run the database script against your local MySQL to create the database (`hospital`) and individual tables (`assistant`, `doctor`, `patient`, `medicine`, `billing`):
```bash
mysql -u root < init.sql
```
*Note: The application is configured to connect to MySQL using username `root` and an empty password `""`. If you have a custom database password, update the credentials inside `/WebProject/src/GetConnection.java`.*

### Step 3: Compile & Build the Application
Use Maven to clean the directory, compile the Java servlet classes, compile resources, and bundle them into a Web Archive (`.war`) file:
```bash
mvn clean package
```
This compiles the classes to `target/classes` and creates the deployable package `target/hospital-1.0-SNAPSHOT.war`.

### Step 4: Deploy to Tomcat
Copy the generated WAR package into your Tomcat server's `webapps` folder, renaming it to `hospital.war` to establish the `/hospital` context path:
```bash
# For Homebrew Tomcat 9 on macOS:
cp target/hospital-1.0-SNAPSHOT.war /opt/homebrew/opt/tomcat@9/libexec/webapps/hospital.war
```
Tomcat will automatically detect, unpack, and deploy the application within a few seconds.

---

## Accessing the Application

Open your browser and navigate to:
* **Home Page**: [http://localhost:8080/hospital/index.html](http://localhost:8080/hospital/index.html)
* **Direct Staff Login**: [http://localhost:8080/hospital/login.html](http://localhost:8080/hospital/login.html)
* **Direct Staff Signup**: [http://localhost:8080/hospital/newAssistant.html](http://localhost:8080/hospital/newAssistant.html)

### Default Login Credentials
You can log in to the dashboard immediately using the pre-loaded assistant credentials:
* **Email/ID**: `test@hospital.com`
* **Password**: `testpassword`
