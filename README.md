# College Admission Portal

A Java-based desktop application designed to simplify and manage essential college administration activities. The system provides a centralized interface for managing student and teacher records, examinations, marks, fee structures, and login access.

## Overview

The College Admission Portal is an academic project developed to demonstrate how Java desktop applications can support day-to-day college management operations. It uses a graphical user interface to organize administrative information and connects to a MySQL database for data management.

## Features

- **Login System** – Provides a login interface to access the application.
- **Student Management** – Screens for managing student-related information.
- **Teacher Management** – Screens for maintaining teacher records.
- **Examination Management** – Provides examination-related functionality.
- **Marks Management** – Screens for managing student marks.
- **Fee Management** – Includes fee structure information.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Application development |
| Java Swing | Desktop graphical user interface |
| MySQL | Database management |
| Apache Ant | Project build automation |
| NetBeans IDE | Development environment |

## Project Structure

The project follows a NetBeans/Apache Ant Java project structure. It includes Java source files, application forms, build configuration files, and supporting project resources.

## Getting Started

### Prerequisites

- Java Development Kit (JDK)
- MySQL Server
- NetBeans IDE
- Apache Ant (if not managed through NetBeans)

### Installation and Setup

1. Clone or download this repository.
2. Open NetBeans IDE.
3. Select **File → Open Project** and choose the project folder.
4. Create a MySQL database named `universitymanagementsystem`.
5. Configure the database connection with your local MySQL credentials.
6. Ensure the database tables required by the application are created.
7. Build and run the application from NetBeans.

### Database Configuration

The application expects a MySQL database named:

`universitymanagementsystem`

Example JDBC connection:

`jdbc:mysql:///universitymanagementsystem`

Configure the database connection according to your local MySQL setup. Do not commit database passwords or other sensitive credentials.

**Note:** A database schema and sample data are not currently included in this repository. The required tables must be created before the application can run successfully.

## Learning Outcomes

This project demonstrates practical experience with:

- Java application development
- Object-oriented programming concepts
- Building desktop interfaces using Java Swing
- Connecting Java applications with MySQL
- Organizing and managing application data
- Working with NetBeans and Apache Ant

## Limitations

- Database schema and sample records are not included.
- The application is intended for academic and learning purposes.
- Authentication and database operations may require additional security improvements before production use.

## Project Type

Academic Project | Java Desktop Application | College Administration System
